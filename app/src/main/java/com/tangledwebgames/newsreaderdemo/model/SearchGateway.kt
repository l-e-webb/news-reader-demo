package com.tangledwebgames.newsreaderdemo.model

import android.util.Log
import com.tangledwebgames.newsreaderdemo.BuildConfig
import com.tangledwebgames.newsreaderdemo.util.htmlToPlainText
import com.tangledwebgames.newsreaderdemo.util.logTag
import io.ktor.client.request.get
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

class SearchGateway {

    companion object {
        private const val SEARCH_URL_BASE = "https://content.guardianapis.com/search"
        private const val SEARCH_ARG_FIELDS = "byline,headline,trailText"
        private const val SEARCH_PARAM_FIELDS = "show-fields"
        private const val SEARCH_PARAM_KEY = "api-key"
        private const val SEARCH_PARAM_PAGE_SIZE = "page-size"
        private const val SEARCH_PARAM_QUERY = "q"
    }

    sealed class Response {
        object Error : Response()
        data class Success(val results: List<SearchResultItem>): Response()
    }


    private val httpClient by lazy {
        SingletonProvider.httpClient
    }

    private val json: Json by lazy {
        Json {
            ignoreUnknownKeys = true
        }
    }

    suspend fun executeSearch(query: String, numResults: Int = 10): Response {
        val httpResponse: HttpResponse = try {
            makeRequest(query, numResults)
        } catch (t: Throwable) {
            Log.e(logTag(), "Error executing HTTP request", t)
            return Response.Error
        }
        return if (httpResponse.status.value == 200) {
            parseResults(httpResponse.bodyAsText())
        } else {
            Log.d(
                logTag(),
                "Failed HTTP request: " + httpResponse.status.description
            )
            Response.Error
        }
    }

    private suspend fun makeRequest(query: String, numResults: Int): HttpResponse {
        return httpClient.get(SEARCH_URL_BASE) {
            url {
                parameters.append(SEARCH_PARAM_FIELDS, SEARCH_ARG_FIELDS)
                parameters.append(SEARCH_PARAM_KEY, BuildConfig.API_KEY)
                parameters.append(SEARCH_PARAM_PAGE_SIZE, numResults.toString())
                parameters.append(SEARCH_PARAM_QUERY, query)
            }
        }
    }

    private fun parseResults(responseBody: String): Response = try {
        json.decodeFromString<ResponseBody>(responseBody)
            .response
            .results
            .map { it.toSearchResult() }
            .let { Response.Success(it) }
    } catch (t: Throwable) {
        Log.e(logTag(), t.message, t)
        Response.Error
    }

    @Serializable
    private data class ResponseBody(
        val response: Response
    ) {
        @Serializable
        data class Response(
            val total: Int,
            val startIndex: Int,
            val pageSize: Int,
            val pages: Int,
            val results: List<ResultItem>
            // TODO: orderBy
        )

        @Serializable
        data class ResultItem(
            val id: String,
            val fields: Fields,
            val webPublicationDate: String,
            val webTitle: String,
            val webUrl: String,
        ) {
            fun toSearchResult(): SearchResultItem = SearchResultItem(
                id = id,
                byline = fields.byline?.htmlToPlainText(),
                headline = fields.headline.htmlToPlainText(),
                publicationDateTime = webPublicationDate,
                summary = fields.trailText.htmlToPlainText(),
                webUrl = webUrl
            )
        }

        @Serializable
        data class Fields(
            val byline: String? = null,
            val headline: String,
            val trailText: String
        )
    }
}
package com.tangledwebgames.newsreaderdemo.model

import android.util.Log
import com.tangledwebgames.newsreaderdemo.BuildConfig
import io.ktor.client.request.get
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import io.ktor.http.encodeURLQueryComponent
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive

class SearchGateway {

    companion object {
        private const val SEARCH_URL = "https://content.guardianapis.com/search?show-fields=headline,trailText,byline&q={query}&api-key={key}"
    }

    sealed class Response {
        object Error : Response()
        data class Success(val results: List<SearchResult>): Response()
    }

    private val httpClient = SingletonProvider.httpClient

    suspend fun executeSearch(query: String): Response {
        val httpResponse: HttpResponse = try {
            httpClient.get(buildQueryUrl(query))
        } catch (t: Throwable) {
            Log.e(SearchGateway::class.simpleName, "Error executing HTTP request", t)
            return Response.Error
        }
        return if (httpResponse.status.value == 200) {
            parseResults(httpResponse.bodyAsText())
        } else {
            Log.d(
                SearchGateway::class.simpleName,
                "Failed HTTP request: " + httpResponse.status.description
            )
            Log.d(SearchGateway::class.simpleName, httpResponse.call.request.url.toString())
            Response.Error
        }
    }

    private fun buildQueryUrl(query: String): String {
        return SEARCH_URL
            .replace("{query}", query.encodeURLQueryComponent())
            .replace("{key}", BuildConfig.API_KEY)
    }

    private fun parseResults(responseBody: String): Response = try {
        Json.parseToJsonElement(responseBody).jsonObject
            .getValue("response").jsonObject
            .getValue("results").jsonArray
            .map { resultJson -> parseResult(resultJson.jsonObject) }
            .let { resultList -> Response.Success(resultList) }
    } catch (t: Throwable) {
        Log.e(SearchGateway::class.simpleName, t.message, t)
        Response.Error
    }

    private fun parseResult(result: JsonObject): SearchResult {
        val fields = result.getValue("fields").jsonObject
        return SearchResult(
            id = result.getValue("id").jsonPrimitive.content,
            byline = fields["byline"]?.jsonPrimitive?.content,
            headline = fields.getValue("headline").jsonPrimitive.content,
            publicationDateTime = result.getValue("webPublicationDate").jsonPrimitive.content,
            summary = fields.getValue("trailText").jsonPrimitive.content,
            webUrl = result.getValue("webUrl").jsonPrimitive.content
        )
    }
}
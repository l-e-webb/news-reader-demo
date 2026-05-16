package com.tangledwebgames.newsreaderdemo.model

import java.time.Instant

class SearchDomain {

    companion object {
        const val NUM_RESULTS: Int = 25
        const val MAX_SEARCH_AGE: Int = 1 * 60 * 60 * 1000 // 1 hr in milliseconds
    }

    sealed class SearchResponse {
        object Error: SearchResponse()
        data class Success(val results: SearchResults): SearchResponse()
    }

    private val gateway: SearchGateway by lazy {
        SingletonProvider.searchGateway
    }

    private val repository: SearchResultRepository by lazy {
        SingletonProvider.searchResultRepository
    }

    suspend fun getSearchResults(query: String): SearchResponse {
        val results: SearchResults = repository.getResults(query)
            ?.takeIf { !isSearchResultTooOld(it) }
            ?: fetchNewSearchResults(query)
            ?: return SearchResponse.Error
        return SearchResponse.Success(results)

    }

    private suspend fun fetchNewSearchResults(query: String): SearchResults? {
        val response = gateway.executeSearch(query, NUM_RESULTS)
        return if (response is SearchGateway.Response.Success) {
            SearchResults(
                query = query,
                searchTimeMillis = Instant.now().toEpochMilli(),
                resultList = response.results
            ).also {
                repository.putResults(it)
            }
        } else {
            null
        }
    }

    private fun isSearchResultTooOld(result: SearchResults): Boolean {
        return (Instant.now().toEpochMilli() - result.searchTimeMillis) > MAX_SEARCH_AGE
    }
}
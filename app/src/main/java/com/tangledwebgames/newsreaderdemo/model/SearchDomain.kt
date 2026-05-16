package com.tangledwebgames.newsreaderdemo.model

class SearchDomain {

    private val gateway: SearchGateway by lazy {
        SingletonProvider.searchGateway
    }

    suspend fun getSearchResults(query: String): List<SearchResult> {
        val response = gateway.executeSearch(query)
        if (response is SearchGateway.Response.Success) {
            return response.results
        } else {
            throw Exception("Error retrieving search results.")
        }
    }

    private fun getMockSearchResult(id: Int): SearchResult = SearchResult(
        id = id.toString(),
        byline = "Jane Doe",
        headline = "Lorem ipsum cueat est",
        publicationDateTime = "2026-01-01T12:00:00Z",
        summary = "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Nunc quis lobortis elit, ut vestibulum metus. Proin rutrum varius nunc, a maximus mi tempor nec. Proin sem ipsum, mollis egestas felis interdum, dictum sodales sem.",
        webUrl = "https://example.com"
    )
}
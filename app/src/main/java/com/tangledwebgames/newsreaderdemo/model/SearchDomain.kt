package com.tangledwebgames.newsreaderdemo.model

import kotlinx.coroutines.delay

object SearchDomain {

    suspend fun getSearchResults(query: String): List<SearchResult> {
        // TODO: implement properly. This is a placeholder for testing.
        delay(5000)
        return List(10) { index ->
            getMockSearchResult(id = index)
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
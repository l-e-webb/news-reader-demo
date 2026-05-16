package com.tangledwebgames.newsreaderdemo.model

import kotlinx.serialization.Serializable

@Serializable
data class SearchResults(
    val query: String,
    val searchTimeMillis: Long,
    val resultList: List<SearchResultItem>
)

@Serializable
data class SearchResultItem(
    val id: String,
    val byline: String?,
    val headline: String,
    val publicationDateTime: String,
    val summary: String,
    val webUrl: String
)

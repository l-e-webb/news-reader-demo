package com.tangledwebgames.newsreaderdemo.model

data class SearchResult(
    val id: String,
    val byline: String?,
    val headline: String,
    val publicationDateTime: String,
    val summary: String,
    val webUrl: String
)

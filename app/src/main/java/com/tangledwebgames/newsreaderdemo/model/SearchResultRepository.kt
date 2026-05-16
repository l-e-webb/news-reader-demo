package com.tangledwebgames.newsreaderdemo.model

interface SearchResultRepository {
    fun getResults(query: String): SearchResults?
    fun hasResults(query: String): Boolean
    fun putResults(results: SearchResults)
}
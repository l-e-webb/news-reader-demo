package com.tangledwebgames.newsreaderdemo.model

/**
 * A simple [SearchResultRepository] that holds results in memory. Results do not persist after the
 * app closes.
 */
class SimpleSearchResultRepository: SearchResultRepository {
    private val resultsMap = mutableMapOf<String, SearchResults>()

    override fun getResults(query: String): SearchResults? {
        return resultsMap[query]
    }

    override fun hasResults(query: String): Boolean {
        return query in resultsMap.keys
    }

    override fun putResults(results: SearchResults) {
        resultsMap[results.query] = results
    }
}
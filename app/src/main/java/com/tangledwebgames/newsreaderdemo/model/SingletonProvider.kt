package com.tangledwebgames.newsreaderdemo.model

import io.ktor.client.HttpClient
import io.ktor.client.engine.cio.CIO

/**
 * A simple dependency provider that initializes singletons on demand.
 */
object SingletonProvider {

    val httpClient: HttpClient by lazy {
        HttpClient(CIO)
    }

    val searchDomain: SearchDomain by lazy {
        SearchDomain()
    }

    val searchGateway: SearchGateway by lazy {
        SearchGateway()
    }

    val searchResultRepository: SearchResultRepository by lazy {
        SimpleSearchResultRepository()
    }
}
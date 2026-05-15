package com.tangledwebgames.newsreaderdemo.model

/**
 * A simple dependency provider that initializes singletons on demand.
 */
object SingletonProvider {

    val searchDomain: SearchDomain by lazy {
        SearchDomain()
    }
}
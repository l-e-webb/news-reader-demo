package com.tangledwebgames.newsreaderdemo.util

inline fun<reified T> T.logTag(): String {
    return T::class.simpleName ?: T::class.toString()
}
package com.tangledwebgames.newsreaderdemo.ui.viewmodel

import android.util.Log
import androidx.compose.foundation.text.input.TextFieldState
import androidx.lifecycle.ViewModel

class SearchScreenViewModel: ViewModel() {

    val searchQuery = TextFieldState("")

    var executeSearch: (String) -> Unit = {}

    fun onSearchButtonClick() {
        //TODO
        Log.d("SearchScreen", "Search button clicked with query ${searchQuery.text}")
    }
}
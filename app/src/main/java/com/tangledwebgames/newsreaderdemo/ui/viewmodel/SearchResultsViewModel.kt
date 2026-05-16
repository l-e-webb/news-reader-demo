package com.tangledwebgames.newsreaderdemo.ui.viewmodel

import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tangledwebgames.newsreaderdemo.model.SearchDomain
import com.tangledwebgames.newsreaderdemo.model.SearchResultItem
import com.tangledwebgames.newsreaderdemo.model.SingletonProvider
import com.tangledwebgames.newsreaderdemo.util.logTag
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.launch

class SearchResultsViewModel: ViewModel() {

    sealed class State {
        object InProgress : State()
        object Error : State()
        object NoResults: State()
        data class Results(
            val resultList: List<SearchResultItem>
        ): State()
    }

    val state = mutableStateOf<State>(State.InProgress)

    val queryText = mutableStateOf("")

    private val domain: SearchDomain by lazy {
        SingletonProvider.searchDomain
    }

    fun executeSearch(query: String) {
        queryText.value = "\"$query\""
        state.value = State.InProgress
        viewModelScope.launch(
            CoroutineExceptionHandler { _, t ->
                Log.e(
                    this@SearchResultsViewModel.logTag(),
                    "Unable to retrieve search results",
                    t
                )
                state.value = State.Error
            }
        ) {
            val searchResponse: SearchDomain.SearchResponse = domain.getSearchResults(query)
            state.value = if (searchResponse is SearchDomain.SearchResponse.Success) {
                if (searchResponse.results.resultList.isNotEmpty()) {
                    State.Results(searchResponse.results.resultList)
                } else {
                    State.NoResults
                }
            } else {
                State.Error
            }
        }
    }
}
package com.tangledwebgames.newsreaderdemo.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.tangledwebgames.newsreaderdemo.R
import com.tangledwebgames.newsreaderdemo.model.SearchResultItem
import com.tangledwebgames.newsreaderdemo.ui.viewmodel.SearchResultsViewModel
import com.tangledwebgames.newsreaderdemo.util.formatIsoDateTimeString

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchResultsScreen(
    searchQuery: String,
    viewModel: SearchResultsViewModel = viewModel(),
    navigateBack: () -> Unit
) {
    val state by remember { viewModel.state }
    val queryText by remember { viewModel.queryText }
    viewModel.executeSearch(searchQuery)

    Scaffold(
        topBar = {
            TopAppBar(
                colors = topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary
                ),
                title = {
                    Text(
                        text = stringResource(R.string.app_name),
                        style = MaterialTheme.typography.titleMedium
                    )
                },
                navigationIcon = {
                    IconButton(onClick = navigateBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back button"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            Text(
                modifier = Modifier.padding(8.dp),
                text = queryText,
                style = MaterialTheme.typography.bodyLarge
            )
            HorizontalDivider()
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                SearchResultsContents(state)
            }
        }
    }
}

@Composable
private fun SearchResultsContents(state: SearchResultsViewModel.State) {
    when (state) {
        SearchResultsViewModel.State.InProgress -> {
            CircularProgressIndicator(
                color = MaterialTheme.colorScheme.secondary,
                trackColor = MaterialTheme.colorScheme.surfaceVariant
            )
        }
        SearchResultsViewModel.State.Error -> {
            Text(
                modifier = Modifier.width(250.dp),
                text = "An unknown error occurred. Try again later.",
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodyLarge
            )
        }
        SearchResultsViewModel.State.NoResults -> {
            Text(
                modifier = Modifier.width(250.dp),
                text = "No results found. Try a different search term.",
                style = MaterialTheme.typography.bodyLarge
            )
        }
        is SearchResultsViewModel.State.Results -> {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(state.resultList) {
                    SearchResultItem(it)
                }
            }
        }
    }
}

@Composable
private fun SearchResultItem(item: SearchResultItem) {
    Column(
        modifier = Modifier.padding(12.dp)
    ) {
        Text(
            text = item.headline,
            style = MaterialTheme.typography.titleSmall
        )
        Spacer(modifier = Modifier.height(2.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                modifier = Modifier.weight(1f),
                text = item.byline?.let { "By $it" } ?: "",
                style = MaterialTheme.typography.labelMedium
            )
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = formatIsoDateTimeString(
                    dateTimeString = item.publicationDateTime,
                    pattern = "MMM dd YYYY"
                ),
                style = MaterialTheme.typography.labelMedium
            )
        }
        Text(
            text = item.summary,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}
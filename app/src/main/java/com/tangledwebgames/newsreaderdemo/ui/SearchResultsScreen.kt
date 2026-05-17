package com.tangledwebgames.newsreaderdemo.ui

import android.content.Intent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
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
    val ctx = LocalContext.current

    val state by remember { viewModel.state }
    val queryText by remember { viewModel.queryText }
    val detailDialogueItem by remember { viewModel.detailDialogueItem }

    LaunchedEffect(viewModel.openArticleEvent) {
        viewModel.openArticleEvent.collect { urlString ->
            ctx.startActivity(
                Intent(
                    Intent.ACTION_VIEW,
                    urlString.toUri()
                )
            )
        }
    }

    viewModel.executeSearch(searchQuery)

    Scaffold(
        topBar = {
            TopAppBar(
                colors = topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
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
        Column(
            modifier = Modifier.padding(innerPadding)
                .background(MaterialTheme.colorScheme.background)
        ) {
            Box(modifier = Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.surfaceContainerLowest)) {
                Text(
                    modifier = Modifier.padding(8.dp),
                    text = queryText,
                    color = MaterialTheme.colorScheme.onSurface,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
            HorizontalDivider()
            Box(
                modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
                contentAlignment = Alignment.Center
            ) {
                SearchResultsContents(
                    state = state,
                    onResultItemClicked = { resultItem ->
                        viewModel.onResultItemClicked(resultItem)
                    }
                )
            }
        }
    }

    detailDialogueItem?.let { item ->
        DetailDialogue(
            item = item,
            onDismiss = { viewModel.onDetailDialogueCancelButtonClicked() },
            onReadFullArticle = { viewModel.onReadFullArticleButtonClicked(it) }
        )
    }
}

@Composable
private fun SearchResultsContents(
    state: SearchResultsViewModel.State,
    onResultItemClicked: (SearchResultItem) -> Unit
) {
    when (state) {
        SearchResultsViewModel.State.InProgress -> {
            CircularProgressIndicator(
                color = MaterialTheme.colorScheme.secondary,
                trackColor = MaterialTheme.colorScheme.surfaceVariant
            )
        }
        SearchResultsViewModel.State.Error -> {
            ErrorDisplay()
        }
        SearchResultsViewModel.State.NoResults -> {
            Text(
                modifier = Modifier.width(250.dp),
                text = "No results found. Try a different search term.",
                color = MaterialTheme.colorScheme.onBackground,
                style = MaterialTheme.typography.bodyLarge
            )
        }
        is SearchResultsViewModel.State.Results -> {
            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(state.resultList) {
                    SearchResultListItem(it, onResultItemClicked)
                }
            }
        }
    }
}

@Composable
private fun SearchResultListItem(
    item: SearchResultItem,
    onClick: (SearchResultItem) -> Unit
) {
    ListItem(
        headlineContent = {
            Text(
                text = item.headline,
                color = MaterialTheme.colorScheme.onBackground,
                style = MaterialTheme.typography.titleSmall
            )
        },
        modifier = Modifier.clickable {
            onClick(item)
        },
        supportingContent = {
            Column {
                item.byline?.let { byline ->
                    Text(
                        text = byline,
                        color = MaterialTheme.colorScheme.onBackground,
                        style = MaterialTheme.typography.labelMedium
                    )
                }
                Text(
                    text = formatIsoDateTimeString(
                        dateTimeString = item.publicationDateTime,
                        pattern = "MMM dd"
                    ),
                    color = MaterialTheme.colorScheme.onBackground,
                    style = MaterialTheme.typography.labelMedium
                )
            }
        }
    )
}

@Composable
private fun ErrorDisplay() {
    Column(
        modifier = Modifier.width(275.dp).background(MaterialTheme.colorScheme.errorContainer),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(16.dp))
        Icon(
            Icons.Filled.Info,
            contentDescription = "Info icon",
            tint = MaterialTheme.colorScheme.onErrorContainer,
        )
        Text(
            modifier = Modifier.padding(16.dp),
            text = "An unknown error occurred. Try again later.",
            color = MaterialTheme.colorScheme.onErrorContainer,
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

@Composable
private fun DetailDialogue(
    item: SearchResultItem,
    modifier: Modifier = Modifier,
    onDismiss: () -> Unit = {},
    onReadFullArticle: (SearchResultItem) -> Unit = {}
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            Button(onClick = { onReadFullArticle(item) }) {
                Text("Read full article")
            }
        },
        modifier = modifier,
        dismissButton = {
            Button(onClick = onDismiss) {
                Text("Close")
            }
        },
        title = {
            Text(
                text = item.headline,
                style = MaterialTheme.typography.titleSmall
            )
        },
        text = {
            Column {
                item.byline?.let {
                    Text(
                        text = it,
                        style = MaterialTheme.typography.labelMedium
                    )
                }
                Text(
                    text = formatIsoDateTimeString(
                        dateTimeString = item.publicationDateTime,
                        pattern = "MMM dd, yyyy"
                    ),
                    style = MaterialTheme.typography.labelMedium
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = item.summary,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        },
        containerColor = MaterialTheme.colorScheme.surfaceBright,
        titleContentColor = MaterialTheme.colorScheme.onSurface,
        textContentColor = MaterialTheme.colorScheme.onSurface
    )
}
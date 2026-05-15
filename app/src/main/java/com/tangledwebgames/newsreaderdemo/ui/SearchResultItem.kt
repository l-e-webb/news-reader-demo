package com.tangledwebgames.newsreaderdemo.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.tangledwebgames.newsreaderdemo.model.SearchResult
import com.tangledwebgames.newsreaderdemo.ui.theme.NewsReaderDemoTheme
import com.tangledwebgames.newsreaderdemo.ui.theme.Typography

@Composable
fun SearchResultItem(item: SearchResult) {
    Column(
        modifier = Modifier.padding(16.dp)
    ) {
        Text(
            text = item.headline,
            style = MaterialTheme.typography.titleLarge
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "By ${item.byline}",
                style = MaterialTheme.typography.labelMedium
            )
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = item.publicationDateTime,
                style = MaterialTheme.typography.labelMedium
            )
        }
        Text(
            text = item.summary,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

@Composable
@Preview
fun SearchResultItemPreview() {
    NewsReaderDemoTheme {
        SearchResultItem(SearchResult(
            id = "id",
            byline = "Jane Doe",
            headline = "Lorem ipsum dolor sit amet",
            publicationDateTime = "2026-05-15T12:00:00Z",
            summary = "Curabitur finibus dui at lectus volutpat semper. Nam non sollicitudin ex. Morbi at felis sagittis, gravida dui in, luctus nibh. Aliquam a arcu bibendum, hendrerit metus eget, tempor nulla.",
            webUrl = "https://example.com"
        ))
    }
}
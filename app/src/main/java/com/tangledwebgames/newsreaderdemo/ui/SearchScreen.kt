package com.tangledwebgames.newsreaderdemo.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.tangledwebgames.newsreaderdemo.R

@Composable
fun SearchScreen(
    modifier: Modifier = Modifier,
    onSearch: (String) -> Unit
) {
    val searchFieldState = rememberTextFieldState("")
    Column(
        modifier = modifier.fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.weight(0.8f))
        Text(
            text = "News Reader Demo",
            color = MaterialTheme.colorScheme.onBackground,
            style = MaterialTheme.typography.titleLarge)
        Image(
            painter = painterResource(R.mipmap.ic_launcher_alt),
            contentDescription = "App logo",
            modifier = Modifier.size(64.dp)
        )
        Spacer(modifier = Modifier.weight(0.33f))
        TextField(
            state = searchFieldState,
            modifier = Modifier.fillMaxWidth().padding(horizontal = 32.dp),
            leadingIcon = {
                Icon(
                    Icons.Filled.Search,
                    contentDescription = "Search icon"
                )
            },
            lineLimits = TextFieldLineLimits.SingleLine,
            textStyle = MaterialTheme.typography.bodyLarge
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                if (searchFieldState.text.isNotBlank()) {
                    onSearch(searchFieldState.text.toString())
                }
            },
            modifier = Modifier.width(200.dp)
        ) {
            Text("Search")
        }
        Spacer(modifier = Modifier.weight(1f))
    }
}
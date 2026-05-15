package com.tangledwebgames.newsreaderdemo.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.tangledwebgames.newsreaderdemo.R
import com.tangledwebgames.newsreaderdemo.ui.viewmodel.SearchScreenViewModel

@Composable
fun SearchScreen(
    viewModel: SearchScreenViewModel = viewModel()
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.weight(1f))
        Text(text = "News Reader Demo", style = MaterialTheme.typography.titleLarge)
        Image(
            painter = painterResource(R.mipmap.ic_launcher_alt),
            contentDescription = "App logo",
            modifier = Modifier.size(64.dp)
        )
        Spacer(modifier = Modifier.weight(0.4f))
        TextField(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 32.dp),
            state = viewModel.searchQuery,
            lineLimits = TextFieldLineLimits.SingleLine,
            textStyle = MaterialTheme.typography.bodyLarge
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = { viewModel.onSearchButtonClick() },
            modifier = Modifier.width(200.dp)
        ) {
            Text("Search")
        }
        Spacer(modifier = Modifier.weight(1f))
    }
}
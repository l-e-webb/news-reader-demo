package com.tangledwebgames.newsreaderdemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.tangledwebgames.newsreaderdemo.ui.SearchResultsScreen
import com.tangledwebgames.newsreaderdemo.ui.SearchScreen
import com.tangledwebgames.newsreaderdemo.ui.theme.NewsReaderDemoTheme
import kotlinx.serialization.Serializable

@OptIn(ExperimentalMaterial3Api::class)
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NewsReaderDemoTheme {
                NewsReaderNavHost()
            }
        }
    }
}

@Composable
fun NewsReaderNavHost(modifier: Modifier = Modifier) {
    val navHostController: NavHostController = rememberNavController()
    NavHost(
        modifier = modifier,
        navController = navHostController,
        startDestination = Screen.Search
    ) {
        composable<Screen.Search> {
            SearchScreen(
                onSearch =  { query ->
                    navHostController.navigate(
                        route = Screen.SearchResults(query)
                    )
                }
            )
        }

        composable<Screen.SearchResults> { backStackEntry ->
            val query: String = backStackEntry.toRoute<Screen.SearchResults>().searchQuery
            SearchResultsScreen(
                searchQuery = query,
                navigateBack = {
                    navHostController.popBackStack()
                }
            )
        }
    }
}

sealed interface Screen {
    @Serializable
    object Search

    @Serializable
    data class SearchResults(val searchQuery: String)
}
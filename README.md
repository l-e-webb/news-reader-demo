# News Reader Demo

News Reader Demo is a sample app that displays results from The Guardian's news API. It demonstrates contemporary Android development paradigms, including:

* Written entirely in Kotlin.
* UI created entirely with Jetpack Compose, and themed with Material3 theming.
* MVVM architecture with state hoisted to view model out of Composable UI.
* Navigation handled with the Navigation Component, using the Jetpack Compose `NavHostController`.
* Network request handled with Kotlin networking library `Ktor`.
* Uses Kotlin coroutines for long running operations.

>[!NOTE]
>Note that if you are building this app from source, you must supply your own API key. You can register for one [here](https://open-platform.theguardian.com/access/). To integrate your API key, add the following line to `local.properties` in the project root (you may need to create this file; it is intentionally omitted from the repository):
>
>`API_KEY="{your API key}"`

## Screenshots

![Screenshot of search screen](screenshots/screenshot_search_screen.jpg)![Screenshot of search results screen](screenshots/screenshot_results_screen.jpg)

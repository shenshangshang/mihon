package eu.kanade.tachiyomi.ui.komga

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import mihon.core.navigation.BrowseSourceRoute
import mihon.core.navigation.LocalNavigator
import tachiyomi.source.komga.KomgaSource

@Composable
fun KomgaTab() {
    val navigator = LocalNavigator.current
    LaunchedEffect(navigator) {
        if (navigator.routes.none { it is BrowseSourceRoute }) {
            navigator.push(BrowseSourceRoute(KomgaSource.ID, null))
        }
    }
}

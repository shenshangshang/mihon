package eu.kanade.tachiyomi.ui.browse.migration.sources

import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import eu.kanade.presentation.components.AppBar
import eu.kanade.presentation.components.AppBarActions
import mihon.core.navigation.LocalNavigator
import tachiyomi.i18n.MR
import tachiyomi.presentation.core.components.material.Scaffold
import tachiyomi.presentation.core.i18n.stringResource

@Composable
fun MigrationScreen() {
    val navigator = LocalNavigator.current
    val tab = migrateSourceTab()
    val snackbar = remember { SnackbarHostState() }
    Scaffold(
        topBar = { scrollBehavior ->
            AppBar(
                title = stringResource(MR.strings.label_migration),
                navigateUp = { navigator.pop() },
                scrollBehavior = scrollBehavior,
                actions = {
                    AppBarActions(tab.actions)
                },
            )
        },
        snackbarHost = { SnackbarHost(snackbar) },
    ) { padding ->
        tab.content(padding, snackbar)
    }
}

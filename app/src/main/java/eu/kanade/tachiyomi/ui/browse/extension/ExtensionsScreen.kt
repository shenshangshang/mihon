package eu.kanade.tachiyomi.ui.browse.extension

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dev.zacsweers.metrox.viewmodel.metroViewModel
import eu.kanade.presentation.components.AppBarActions
import eu.kanade.presentation.components.AppBarTitle
import eu.kanade.presentation.components.SearchToolbar
import mihon.core.navigation.LocalNavigator
import tachiyomi.i18n.MR
import tachiyomi.presentation.core.components.material.Scaffold
import tachiyomi.presentation.core.i18n.stringResource

@Composable
fun ExtensionsScreen() {
    val navigator = LocalNavigator.current
    val viewModel = metroViewModel<ExtensionsViewModel>()
    val query by viewModel.searchQuery.collectAsStateWithLifecycle()
    val tab = extensionsTab(viewModel)
    val snackbar = remember { SnackbarHostState() }
    Scaffold(
        topBar = { scrollBehavior ->
            SearchToolbar(
                searchQuery = query,
                onChangeSearchQuery = { viewModel.search(it) },
                titleContent = { AppBarTitle(stringResource(MR.strings.label_extensions)) },
                navigateUp = { navigator.pop() },
                scrollBehavior = scrollBehavior,
                actions = {
                    if (query == null) {
                        IconButton(onClick = { viewModel.search("") }) {
                            Icon(
                                imageVector = Icons.Outlined.Search,
                                contentDescription = stringResource(MR.strings.action_search),
                            )
                        }
                    }
                    AppBarActions(tab.actions)
                },
            )
        },
        snackbarHost = { SnackbarHost(snackbar) },
    ) { padding ->
        tab.content(padding, snackbar)
    }
}

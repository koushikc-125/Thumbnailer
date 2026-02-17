package com.example.thumbnailer.app

import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.background
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navigation
import com.example.thumbnailer.core.presentation.designsystem.theme.ThumbnailerTheme
import com.example.thumbnailer.detail_screen.SelectedItemViewModel
import com.example.thumbnailer.detail_screen.presentation.DetailScreenAction
import com.example.thumbnailer.detail_screen.presentation.DetailScreenRoot
import com.example.thumbnailer.detail_screen.presentation.DetailScreenViewModel
import com.example.thumbnailer.home_screen.presentation.HomeScreenRoot
import com.example.thumbnailer.home_screen.presentation.HomeScreenViewModel
import com.example.thumbnailer.search_screen.presentation.SearchScreenRoot
import com.example.thumbnailer.search_screen.presentation.SearchScreenViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun App() {
    ThumbnailerTheme {
        val navController = rememberNavController()

        NavHost(
            navController = navController,
            startDestination = Route.NavGraph,
            modifier = Modifier.background(MaterialTheme.colorScheme.background),
            enterTransition = {
                slideInHorizontally(initialOffsetX = { it })
            },
            exitTransition = {
                slideOutHorizontally(targetOffsetX = { -it })
            },
            popEnterTransition = {
                slideInHorizontally(initialOffsetX = { -it })
            },
            popExitTransition = {
                slideOutHorizontally(targetOffsetX = { it })
            }
        ) {
            navigation<Route.NavGraph>(
                startDestination = Route.HomeScreen
            ) {
                composable<Route.HomeScreen> {
                    val vm = koinViewModel<HomeScreenViewModel>()

                    val selectedItemViewModel = it.sharedKoinViewModel<SelectedItemViewModel>(navController)

                    LaunchedEffect(selectedItemViewModel) {
                        selectedItemViewModel.onSelectItem(null)
                    }

                    HomeScreenRoot(
                        viewModel = vm,
                        onSearchButtonClick = {
                            navController.navigate(Route.SearchScreen)
                        },
                        onItemClick = { item ->
                            selectedItemViewModel.onSelectItem(item)
                            navController.navigate(
                                Route.DetailScreen(item.itemId)
                            )
                        }
                    )
                }
                composable<Route.SearchScreen> {
                    val vm = koinViewModel<SearchScreenViewModel>()

                    val selectedItemViewModel = it.sharedKoinViewModel<SelectedItemViewModel>(navController)

                    LaunchedEffect(selectedItemViewModel) {
                        selectedItemViewModel.onSelectItem(null)
                    }

                    SearchScreenRoot(
                        vm = vm,
                        onBackClick = {
                            navController.navigateUp()
                        },
                        onItemClick = { result ->
                            selectedItemViewModel.onSelectItem(result)
                            navController.navigate(
                                Route.DetailScreen(result.itemId)
                            )
                        },
                        onClearItemClick = { itemId ->

                        }
                    )
                }
                composable<Route.DetailScreen> {
                    val vm = koinViewModel<DetailScreenViewModel>()

                    val selectedItemViewModel = it.sharedKoinViewModel<SelectedItemViewModel>(navController)

                    val selectedItem by selectedItemViewModel.selectedItem.collectAsStateWithLifecycle()

                    LaunchedEffect(selectedItem) {
                        selectedItem?.let {
                            vm.onAction(DetailScreenAction.OnSelectedBookChange(it))
                        }
                    }
                    DetailScreenRoot(
                        viewModel = vm,
                        onBackPress = {
                            navController.navigateUp()
                        }
                    )
                }
            }
        }
    }
}

@Composable
private inline fun <reified T : ViewModel> NavBackStackEntry.sharedKoinViewModel(
    navController: NavController,
): T {
    val navGraphRoute = destination.parent?.route ?: return koinViewModel<T>()
    val parentEntry = remember(this) {
        navController.getBackStackEntry(navGraphRoute)
    }
    return koinViewModel(
        viewModelStoreOwner = parentEntry
    )
}

package com.example.thumbnailer.app

import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navigation
import com.example.thumbnailer.core.presentation.designsystem.theme.ThumbnailerTheme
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

                    HomeScreenRoot(
                        viewModel = vm,
                        onSearchButtonClick = {
                            navController.navigate(Route.SearchScreen)
                        }
                    )
                }
                composable<Route.SearchScreen> {
                    val vm = koinViewModel<SearchScreenViewModel>()

                    SearchScreenRoot(
                        vm = vm,
                        onItemClick = {},
                        onBackPress = {
                            navController.navigateUp()
                        }
                    )
                }
                composable<Route.DetailScreen> {
                    val vm = koinViewModel<DetailScreenViewModel>()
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
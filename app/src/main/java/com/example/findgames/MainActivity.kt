package com.example.findgames

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.findgames.data.GameRepository
import com.example.findgames.ui.theme.FindGamesTheme
import com.example.findgames.ui.theme.FindGamesViewModel
import com.example.findgames.ui.theme.screens.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FindGamesTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val viewModel: FindGamesViewModel = viewModel()
                    val navController = rememberNavController()

                    NavHost(
                        navController = navController,
                        startDestination = "main",
                        enterTransition = {
                            slideInHorizontally(
                                initialOffsetX = { it },
                                animationSpec = tween(300)
                            ) + fadeIn(animationSpec = tween(300))
                        },
                        exitTransition = {
                            slideOutHorizontally(
                                targetOffsetX = { -it },
                                animationSpec = tween(300)
                            ) + fadeOut(animationSpec = tween(300))
                        },
                        popEnterTransition = {
                            slideInHorizontally(
                                initialOffsetX = { -it },
                                animationSpec = tween(300)
                            ) + fadeIn(animationSpec = tween(300))
                        },
                        popExitTransition = {
                            slideOutHorizontally(
                                targetOffsetX = { it },
                                animationSpec = tween(300)
                            ) + fadeOut(animationSpec = tween(300))
                        }
                    ) {
                        // Главный экран
                        composable("main") {
                            MainScreen(
                                viewModel = viewModel,
                                onSearch = { navController.navigate("search_results") },
                                onOpenPcSpecs = { navController.navigate("pc_specs") },
                                onOpenHistory = { navController.navigate("history") }
                            )
                        }

                        // Характеристики ПК
                        composable("pc_specs") {
                            PcSpecsScreen(
                                viewModel = viewModel,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        // Результаты поиска
                        composable("search_results") {
                            SearchResultsScreen(
                                viewModel = viewModel,
                                onGameClick = { game ->
                                    viewModel.addToHistory(game)
                                    navController.navigate("game_card/${game.id}")
                                },
                                onBack = { navController.popBackStack() }
                            )
                        }

                        // Карточка игры
                        composable(
                            route = "game_card/{gameId}",
                            arguments = listOf(navArgument("gameId") { type = NavType.IntType })
                        ) { backStackEntry ->
                            val gameId = backStackEntry.arguments?.getInt("gameId") ?: return@composable
                            val game = GameRepository.getById(gameId) ?: return@composable

                            GameCardScreen(
                                game = game,
                                viewModel = viewModel,
                                onCompare = { navController.navigate("comparison/$gameId") },
                                onBack = { navController.popBackStack() }
                            )
                        }

                        // Сравнение характеристик
                        composable(
                            route = "comparison/{gameId}",
                            arguments = listOf(navArgument("gameId") { type = NavType.IntType })
                        ) { backStackEntry ->
                            val gameId = backStackEntry.arguments?.getInt("gameId") ?: return@composable
                            val game = GameRepository.getById(gameId) ?: return@composable

                            ComparisonScreen(
                                game = game,
                                viewModel = viewModel,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        // История поиска
                        composable("history") {
                            HistoryScreen(
                                viewModel = viewModel,
                                onGameClick = { game ->
                                    navController.navigate("game_card/${game.id}")
                                },
                                onBack = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }
        }
    }
}
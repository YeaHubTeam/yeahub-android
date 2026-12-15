package ru.yeahub.home.impl

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import org.koin.androidx.compose.koinViewModel
import ru.yeahub.home.impl.presentation.intents.HomeScreenCommand
import ru.yeahub.home.impl.presentation.screen.HomeScreen
import ru.yeahub.home.impl.presentation.viewmodel.HomeViewModel
import ru.yeahub.navigation_api.FeatureApi
import ru.yeahub.navigation_api.FeatureRoute
import ru.yeahub.navigation_api.NavigationPathManager

class HomeFeature : FeatureApi {
    override fun getFeatureName(): String = FeatureRoute.HomeFeature.FEATURE_NAME

    override fun isRootFeature(): Boolean = true

    override fun initialize(pathManager: NavigationPathManager) {
        pathManager.registerFeaturePath(getFeatureName(), getFeatureName())
    }

    override fun registerGraph(
        navGraphBuilder: NavGraphBuilder,
        navController: NavHostController,
        pathManager: NavigationPathManager,
        modifier: Modifier
    ) {
        navGraphBuilder.composable(getFeatureName()) { backStackEntry ->
            val viewModel = koinViewModel<HomeViewModel>()
            val state by viewModel.state.collectAsStateWithLifecycle()

            LaunchedEffect(viewModel, backStackEntry) {
                backStackEntry.lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
                    viewModel.command.collect(::handleCommand)
                }
            }

            HomeScreen(state = state, onEvent = viewModel::onEvent, modifier = modifier)
        }
    }

    private fun handleCommand(command: HomeScreenCommand) {
        when (command) {
            is HomeScreenCommand.NavigateToProfile -> Unit

            is HomeScreenCommand.NavigateToTraining -> Unit

            is HomeScreenCommand.NavigateToInterview -> Unit

            is HomeScreenCommand.NavigateToQuestions -> Unit

            is HomeScreenCommand.NavigateToInterviewHistory -> Unit

            is HomeScreenCommand.NavigateToCollections -> Unit
        }
    }
}

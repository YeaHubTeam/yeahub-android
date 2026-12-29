package ru.yeahub.home.impl.di

import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.bind
import org.koin.dsl.module
import retrofit2.Retrofit
import ru.yeahub.home.impl.HomeFeature
import ru.yeahub.home.impl.data.remote.api.HomeApi
import ru.yeahub.home.impl.data.repository.HomeRepositoryImpl
import ru.yeahub.home.impl.domain.repository.HomeRepository
import ru.yeahub.home.impl.domain.usecase.GetHomeActiveTrainingUseCase
import ru.yeahub.home.impl.domain.usecase.GetHomeActiveTrainingUseCaseImpl
import ru.yeahub.home.impl.domain.usecase.GetHomeCollectionsUseCase
import ru.yeahub.home.impl.domain.usecase.GetHomeCollectionsUseCaseImpl
import ru.yeahub.home.impl.domain.usecase.GetHomeInterviewHistoryUseCase
import ru.yeahub.home.impl.domain.usecase.GetHomeInterviewHistoryUseCaseImpl
import ru.yeahub.home.impl.domain.usecase.GetHomeInterviewStatsUseCase
import ru.yeahub.home.impl.domain.usecase.GetHomeInterviewStatsUseCaseImpl
import ru.yeahub.home.impl.domain.usecase.GetHomeQuestionsUseCase
import ru.yeahub.home.impl.domain.usecase.GetHomeQuestionsUseCaseImpl
import ru.yeahub.home.impl.presentation.mapper.HomeScreenMapper
import ru.yeahub.home.impl.presentation.viewmodel.HomeViewModel
import ru.yeahub.navigation_api.FeatureApi

val homeFeatureModule = module {
    single { HomeFeature() } bind FeatureApi::class

    single<HomeApi> {
        get<Retrofit>().create(HomeApi::class.java)
    }

    single<HomeRepository> {
        HomeRepositoryImpl(
            apiService = get(),
            homeApi = get(),
            session = homeSession,
            historyFilters = homeHistoryFilters
        )
    }

    single { HomeScreenMapper() }

    viewModel {
        HomeViewModel(
            getQuestions = get(),
            getCollections = get(),
            getActiveTraining = get(),
            getInterviewHistory = get(),
            getInterviewStats = get(),
            screenMapper = get(),
        )
    }

    factory<GetHomeQuestionsUseCase> {
        GetHomeQuestionsUseCaseImpl(repository = get())
    }

    factory<GetHomeCollectionsUseCase> {
        GetHomeCollectionsUseCaseImpl(repository = get())
    }

    factory<GetHomeActiveTrainingUseCase> {
        GetHomeActiveTrainingUseCaseImpl(repository = get())
    }

    factory<GetHomeInterviewHistoryUseCase> {
        GetHomeInterviewHistoryUseCaseImpl(repository = get())
    }

    factory<GetHomeInterviewStatsUseCase> {
        GetHomeInterviewStatsUseCaseImpl(repository = get())
    }
}

package ru.yeahub.main.di

import kotlinx.coroutines.flow.flowOf
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module
import ru.yeahub.main.data.mapper.MainCollectionDataToDomainMapper
import ru.yeahub.main.data.mapper.MainInterviewDataToDomainMapper
import ru.yeahub.main.data.mapper.MainInterviewStatisticsDataToDomainMapper
import ru.yeahub.main.data.mapper.MainProfileDataToDomainMapper
import ru.yeahub.main.data.mapper.MainQuestionDataToDomainMapper
import ru.yeahub.main.data.mapper.MainTrainerDataToDomainMapper
import ru.yeahub.main.data.repository.MainCollectionsRepositoryImpl
import ru.yeahub.main.data.repository.MainInterviewHistoryRepositoryImpl
import ru.yeahub.main.data.repository.MainInterviewStatisticsRepositoryImpl
import ru.yeahub.main.data.repository.MainProfileRepositoryImpl
import ru.yeahub.main.data.repository.MainQuestionsRepositoryImpl
import ru.yeahub.main.data.repository.MainTrainerRepositoryImpl
import ru.yeahub.main.domain.entity.MainSession
import ru.yeahub.main.domain.repository.MainCollectionsRepository
import ru.yeahub.main.domain.repository.MainInterviewHistoryRepository
import ru.yeahub.main.domain.repository.MainInterviewStatisticsRepository
import ru.yeahub.main.domain.repository.MainProfileRepository
import ru.yeahub.main.domain.repository.MainQuestionsRepository
import ru.yeahub.main.domain.repository.MainTrainerRepository
import ru.yeahub.main.domain.usecase.GetMainCollectionsUseCase
import ru.yeahub.main.domain.usecase.GetMainInterviewHistoryUseCase
import ru.yeahub.main.domain.usecase.GetMainInterviewStatisticsUseCase
import ru.yeahub.main.domain.usecase.GetMainProfileUseCase
import ru.yeahub.main.domain.usecase.GetMainQuestionsUseCase
import ru.yeahub.main.domain.usecase.GetMainTrainerUseCase
import ru.yeahub.main.presentation.mapper.MainScreenMapper
import ru.yeahub.main.presentation.viewmodel.MainScreenViewModel

val mainFeatureModule = module {

    factory {
        MainQuestionDataToDomainMapper()
    }

    single<MainQuestionsRepository> {
        MainQuestionsRepositoryImpl(
            apiService = get(),
            mapper = get(),
        )
    }

    factory {
        GetMainQuestionsUseCase(
            repository = get(),
        )
    }

    factory {
        MainScreenMapper()
    }

    factory {
        MainCollectionDataToDomainMapper()
    }

    single<MainCollectionsRepository> {
        MainCollectionsRepositoryImpl(
            apiService = get(),
            mapper = get(),
        )
    }

    factory {
        GetMainCollectionsUseCase(
            repository = get(),
        )
    }

    factory {
        MainInterviewDataToDomainMapper()
    }

    single<MainInterviewHistoryRepository> {
        MainInterviewHistoryRepositoryImpl(
            apiService = get(),
            mapper = get(),
        )
    }

    factory {
        GetMainInterviewHistoryUseCase(
            repository = get(),
        )
    }

    factory {
        MainInterviewStatisticsDataToDomainMapper()
    }

    single<MainInterviewStatisticsRepository> {
        MainInterviewStatisticsRepositoryImpl(
            apiService = get(),
            mapper = get(),
        )
    }

    factory {
        GetMainInterviewStatisticsUseCase(
            repository = get(),
        )
    }

    factory {
        MainProfileDataToDomainMapper()
    }

    single<MainProfileRepository> {
        MainProfileRepositoryImpl(
            apiService = get(),
            mapper = get(),
        )
    }

    factory {
        GetMainProfileUseCase(repository = get())
    }

    factory {
        MainTrainerDataToDomainMapper()
    }

    single<MainTrainerRepository> {
        MainTrainerRepositoryImpl(
            apiService = get(),
            mapper = get(),
        )
    }

    factory {
        GetMainTrainerUseCase(repository = get())
    }

    viewModel {
        MainScreenViewModel(
            mapper = get(),
            // До подключения авторизации главный экран работает в гостевом режиме.
            sessions = flowOf(MainSession(isAuthorized = false)),
            getMainProfileUseCase = get(),
            getMainTrainerUseCase = get(),
            getMainQuestionsUseCase = get(),
            getMainCollectionsUseCase = get(),
            getMainInterviewHistoryUseCase = get(),
            getMainInterviewStatisticsUseCase = get(),
        )
    }
}

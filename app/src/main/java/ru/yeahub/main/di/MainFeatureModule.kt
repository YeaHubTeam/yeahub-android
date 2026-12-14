package ru.yeahub.main.di

import org.koin.dsl.module
import ru.yeahub.main.data.mapper.MainQuestionDataToDomainMapper
import ru.yeahub.main.data.repository.MainQuestionsRepositoryImpl
import ru.yeahub.main.domain.repository.MainQuestionsRepository
import ru.yeahub.main.domain.usecase.GetMainQuestionsUseCase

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
}
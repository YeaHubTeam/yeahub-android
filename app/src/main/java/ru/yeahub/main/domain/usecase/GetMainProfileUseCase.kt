package ru.yeahub.main.domain.usecase

import ru.yeahub.main.domain.entity.MainProfileModel
import ru.yeahub.main.domain.repository.MainProfileRepository

class GetMainProfileUseCase(
    private val repository: MainProfileRepository,
) {

    suspend operator fun invoke(): MainProfileModel {
        return repository.getProfile()
    }
}

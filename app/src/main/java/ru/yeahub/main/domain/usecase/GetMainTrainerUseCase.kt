package ru.yeahub.main.domain.usecase

import ru.yeahub.main.domain.entity.MainTrainerModel
import ru.yeahub.main.domain.repository.MainTrainerRepository

class GetMainTrainerUseCase(
    private val repository: MainTrainerRepository,
) {

    suspend operator fun invoke(profileId: String): MainTrainerModel? {
        require(profileId.isNotBlank())

        return repository.getTrainer(profileId)
    }
}

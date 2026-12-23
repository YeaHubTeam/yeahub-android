package ru.yeahub.main.domain.repository

import ru.yeahub.main.domain.entity.MainTrainerModel

interface MainTrainerRepository {

    suspend fun getTrainer(profileId: String): MainTrainerModel?
}

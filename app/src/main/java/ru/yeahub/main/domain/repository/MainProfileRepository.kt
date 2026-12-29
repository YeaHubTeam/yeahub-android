package ru.yeahub.main.domain.repository

import ru.yeahub.main.domain.entity.MainProfileModel

interface MainProfileRepository {

    suspend fun getProfile(): MainProfileModel
}

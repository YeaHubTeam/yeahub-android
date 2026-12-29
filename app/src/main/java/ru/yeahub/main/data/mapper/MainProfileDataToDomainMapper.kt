package ru.yeahub.main.data.mapper

import ru.yeahub.main.domain.entity.MainProfileModel
import ru.yeahub.network_api.models.GetAuthProfileResponse

class MainProfileDataToDomainMapper {

    fun map(dto: GetAuthProfileResponse): MainProfileModel {
        val activeProfile = dto.profiles.firstOrNull { it.isActive == true }

        return MainProfileModel(
            avatarUrl = dto.avatarUrl?.takeIf { it.isNotBlank() },
            activeProfileId = activeProfile?.id?.takeIf { it.isNotBlank() },
        )
    }
}

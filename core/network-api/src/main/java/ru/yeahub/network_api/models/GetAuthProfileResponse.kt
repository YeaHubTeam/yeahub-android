package ru.yeahub.network_api.models

data class GetAuthProfileResponse(
    val avatarUrl: String?,
    val profiles: List<Profile>,
) {
    data class Profile(
        val id: String,
        val isActive: Boolean?,
    )
}

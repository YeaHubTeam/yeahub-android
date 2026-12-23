package ru.yeahub.main.domain.entity

data class MainSession(
    val isAuthorized: Boolean,
    val activeProfileId: String? = null,
)

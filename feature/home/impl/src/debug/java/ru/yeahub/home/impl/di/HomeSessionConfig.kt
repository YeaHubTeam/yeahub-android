package ru.yeahub.home.impl.di

import ru.yeahub.home.impl.data.session.HomeSession

internal fun homeSession(): HomeSession? = HomeSession(
    profileId = "test-profile",
    authorization = "Bearer test-token",
)
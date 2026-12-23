package ru.yeahub.main.domain.usecase

import ru.yeahub.main.domain.entity.MainInterviewModel
import ru.yeahub.main.domain.repository.MainInterviewHistoryRepository

private const val FIRST_PAGE = 1
private const val HISTORY_LIMIT = 4

class GetMainInterviewHistoryUseCase(
    private val repository: MainInterviewHistoryRepository,
) {

    suspend operator fun invoke(profileId: String): List<MainInterviewModel> {
        require(profileId.isNotBlank())

        return repository.getHistory(
            profileId = profileId,
            page = FIRST_PAGE,
            limit = HISTORY_LIMIT,
        )
    }
}

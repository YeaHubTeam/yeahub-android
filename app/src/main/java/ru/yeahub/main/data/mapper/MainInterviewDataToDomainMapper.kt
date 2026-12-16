package ru.yeahub.main.data.mapper

import ru.yeahub.main.domain.entity.MainInterviewModel
import ru.yeahub.network_api.models.GetQuizzesHistoryResponse

class MainInterviewDataToDomainMapper {

    fun map(dto: GetQuizzesHistoryResponse.Quiz): MainInterviewModel {
        val total = dto.fullCount
        val correct = dto.successCount?.takeIf { it >= 0 && (total == null || it <= total) }

        return MainInterviewModel(
            id = dto.id,
            startDate = dto.startDate,
            number = dto.quizNumber,
            correctAnswers = correct,
            incorrectAnswers = if (total != null && correct != null) total - correct else null,
        )
    }

    fun mapList(dto: GetQuizzesHistoryResponse): List<MainInterviewModel> =
        dto.data.map { map(it) }
}

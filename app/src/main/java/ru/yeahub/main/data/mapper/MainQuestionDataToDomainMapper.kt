package ru.yeahub.main.data.mapper

import ru.yeahub.main.domain.entity.MainQuestionModel
import ru.yeahub.network_api.models.GetPublicQuestionsResponse
import ru.yeahub.network_api.models.GetQuestionResponse

class MainQuestionDataToDomainMapper {

    fun map(dto: GetQuestionResponse): MainQuestionModel {
        return MainQuestionModel(
            id = dto.id,
            title = dto.title,
            rate = dto.rate,
            complexity = dto.complexity,
        )
    }

    fun mapList(dto: GetPublicQuestionsResponse): List<MainQuestionModel> {
        return dto.data.map { question ->
            map(question)
        }
    }
}
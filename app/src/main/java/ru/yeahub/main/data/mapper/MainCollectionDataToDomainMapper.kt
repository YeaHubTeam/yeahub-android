package ru.yeahub.main.data.mapper

import ru.yeahub.main.domain.entity.MainCollectionModel
import ru.yeahub.network_api.models.GetCollectionResponse
import ru.yeahub.network_api.models.GetCollectionsResponse

class MainCollectionDataToDomainMapper {

    fun map(dto: GetCollectionResponse): MainCollectionModel {
        return MainCollectionModel(
            id = dto.id,
            title = dto.title,
            imageSrc = dto.imageSrc,
            keywords = dto.keywords.orEmpty(),
            specializations = dto.specializations.map { specialization ->
                specialization.title
            },
            questionsCount = dto.questionsCount,
            isFree = dto.isFree,
        )
    }

    fun mapList(dto: GetCollectionsResponse): List<MainCollectionModel> {
        return dto.data.map { collection ->
            map(collection)
        }
    }
}
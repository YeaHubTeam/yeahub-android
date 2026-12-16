package ru.yeahub.main.presentation.mapper

import ru.yeahub.main.domain.entity.MainCollectionModel
import ru.yeahub.main.domain.entity.MainQuestionModel
import ru.yeahub.main.presentation.state.MainScreenState
import ru.yeahub.main.presentation.state.SectionStatus
import kotlin.collections.map

class MainScreenMapper {

    fun getScreenState(): MainScreenState = MainScreenState.Initial

    fun getQuestionsState(
        questions: List<MainQuestionModel>,
    ): MainScreenState.Content.Questions {
        return MainScreenState.Content.Questions(
            status = if (questions.isEmpty()) {
                SectionStatus.EMPTY
            } else {
                SectionStatus.CONTENT
            },
            items = questions.map { question ->
                MainScreenState.Content.Question(
                    id = question.id,
                    title = question.title,
                    rating = question.rate,
                    difficulty = question.complexity,
                )
            },
        )
    }

    fun getCollectionsState(
        collections: List<MainCollectionModel>,
    ): MainScreenState.Content.Collections {
        return MainScreenState.Content.Collections(
            status = if (collections.isEmpty()) {
                SectionStatus.EMPTY
            } else {
                SectionStatus.CONTENT
            },
            items = collections.map { collection ->
                MainScreenState.Content.CollectionItem(
                    id = collection.id,
                    title = collection.title,
                    imageUrl = collection.imageSrc,
                    tags = collection.keywords.filter { it.isNotBlank() },
                    categories = collection.specializations.filter { it.isNotBlank() },
                    questionsCount = collection.questionsCount,
                    isFree = collection.isFree,
                )
            },
        )
    }
}

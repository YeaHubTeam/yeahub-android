package ru.yeahub.main.presentation.mapper

import ru.yeahub.main.domain.entity.MainQuestionModel
import ru.yeahub.main.presentation.state.MainScreenState
import ru.yeahub.main.presentation.state.SectionStatus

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
}

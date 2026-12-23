package ru.yeahub.main.presentation.mapper

import ru.yeahub.main.domain.entity.MainCollectionModel
import ru.yeahub.main.domain.entity.MainInterviewModel
import ru.yeahub.main.domain.entity.MainInterviewStatisticsModel
import ru.yeahub.main.domain.entity.MainQuestionModel
import ru.yeahub.main.domain.entity.MainTrainerModel
import ru.yeahub.main.presentation.state.MainScreenState
import ru.yeahub.main.presentation.state.SectionStatus
import java.text.ParsePosition
import java.text.SimpleDateFormat
import java.util.Locale
import java.util.TimeZone
import kotlin.math.roundToInt

private const val MAX_PROGRESS_PERCENT = 100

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

    fun getTrainerState(trainer: MainTrainerModel?): MainScreenState.Content.Trainer {
        if (trainer == null) {
            return MainScreenState.Content.Trainer(status = SectionStatus.EMPTY)
        }

        return MainScreenState.Content.Trainer(
            status = SectionStatus.CONTENT,
            quizId = trainer.quizId,
            currentQuestion = trainer.currentQuestion,
            questionsCount = trainer.questionsCount,
            question = trainer.question,
        )
    }

    fun getStatisticsState(
        statistics: MainInterviewStatisticsModel,
    ): MainScreenState.Content.Statistics {
        if (statistics.total == 0) {
            return MainScreenState.Content.Statistics(status = SectionStatus.EMPTY)
        }

        return MainScreenState.Content.Statistics(
            status = SectionStatus.CONTENT,
            progress = statistics.progress.roundToInt().coerceIn(0, MAX_PROGRESS_PERCENT),
            total = statistics.total,
            new = statistics.new,
            inProgress = statistics.inProgress,
            learned = statistics.learned,
        )
    }

    fun getHistoryState(
        interviews: List<MainInterviewModel>,
    ): MainScreenState.Content.History {
        val utc = TimeZone.getTimeZone("UTC")
        val input = SimpleDateFormat("yyyy-MM-dd", Locale.ROOT).apply {
            isLenient = false
            timeZone = utc
        }
        val output = SimpleDateFormat("dd/MM/yyyy", Locale.ROOT).apply {
            timeZone = utc
        }

        return MainScreenState.Content.History(
            status = if (interviews.isEmpty()) SectionStatus.EMPTY else SectionStatus.CONTENT,
            items = interviews.map { interview ->
                val day = interview.startDate.substringBefore('T')
                val date = input.parse(day, ParsePosition(0))?.takeIf { input.format(it) == day }
                MainScreenState.Content.HistoryItem(
                    id = interview.id,
                    date = date?.let { output.format(it) },
                    number = interview.number,
                    correctAnswers = interview.correctAnswers,
                    incorrectAnswers = interview.incorrectAnswers,
                )
            },
        )
    }
}

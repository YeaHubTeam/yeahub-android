package ru.yeahub.main.presentation.mapper

import ru.yeahub.main.domain.entity.MainInterviewModel
import ru.yeahub.main.presentation.state.CollectionsData
import ru.yeahub.main.presentation.state.HistoryData
import ru.yeahub.main.presentation.state.MainPersonalData
import ru.yeahub.main.presentation.state.MainScreenState.Content
import ru.yeahub.main.presentation.state.MainScreenState.SectionStatus
import ru.yeahub.main.presentation.state.QuestionsData
import ru.yeahub.main.presentation.state.StatisticsData
import ru.yeahub.main.presentation.state.TrainerData
import java.text.ParsePosition
import java.text.SimpleDateFormat
import java.util.Locale
import java.util.TimeZone
import kotlin.math.roundToInt

private const val MAX_PROGRESS_PERCENT = 100

class MainScreenMapper {

    internal fun getScreenState(
        questions: QuestionsData,
        collections: CollectionsData,
        personal: MainPersonalData,
        isRefreshing: Boolean,
    ): Content =
        Content(
            avatarUrl = personal.profile?.avatarUrl,
            isRefreshing = isRefreshing,
            trainer = personal.trainer?.let(::getTrainerState),
            statistics = personal.statistics?.let(::getStatisticsState),
            questions = getQuestionsState(questions),
            history = personal.history?.let(::getHistoryState),
            collections = getCollectionsState(collections),
        )

    private fun getQuestionsState(result: QuestionsData): Content.Questions {
        return Content.Questions(
            status = getStatus(result.status, result.items.isEmpty()),
            items = result.items.map { question ->
                Content.Question(
                    id = question.id,
                    title = question.title,
                    rating = question.rate,
                    difficulty = question.complexity,
                )
            },
        )
    }

    private fun getCollectionsState(result: CollectionsData): Content.Collections {
        return Content.Collections(
            status = getStatus(result.status, result.items.isEmpty()),
            items = result.items.map { collection ->
                Content.CollectionItem(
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

    private fun getTrainerState(result: TrainerData): Content.Trainer {
        val trainer = result.trainer
        return Content.Trainer(
            status = getStatus(result.status, trainer == null),
            quizId = trainer?.quizId,
            currentQuestion = trainer?.currentQuestion ?: 0,
            questionsCount = trainer?.questionsCount ?: 0,
            question = trainer?.question.orEmpty(),
        )
    }

    private fun getStatisticsState(result: StatisticsData): Content.Statistics {
        val statistics = result.statistics?.takeIf { it.total > 0 }
        val progress = statistics?.progress?.takeIf { it.isFinite() }
        val status = if (statistics != null && progress == null) {
            SectionStatus.ERROR
        } else {
            getStatus(result.status, statistics == null)
        }

        return Content.Statistics(
            status = status,
            progress = progress?.roundToInt()?.coerceIn(0, MAX_PROGRESS_PERCENT) ?: 0,
            total = statistics?.total ?: 0,
            new = statistics?.new ?: 0,
            inProgress = statistics?.inProgress ?: 0,
            learned = statistics?.learned ?: 0,
        )
    }

    private fun getHistoryState(result: HistoryData): Content.History =
        Content.History(
            status = getStatus(result.status, result.items.isEmpty()),
            items = if (result.items.isEmpty()) emptyList() else mapHistoryItems(result.items),
        )

    private fun getStatus(status: SectionStatus, isEmpty: Boolean): SectionStatus =
        if (status == SectionStatus.CONTENT && isEmpty) SectionStatus.EMPTY else status

    private fun mapHistoryItems(interviews: List<MainInterviewModel>): List<Content.HistoryItem> {
        val utc = TimeZone.getTimeZone("UTC")
        val input = SimpleDateFormat("yyyy-MM-dd", Locale.ROOT).apply {
            isLenient = false
            timeZone = utc
        }
        val output = SimpleDateFormat("dd/MM/yyyy", Locale.ROOT).apply {
            timeZone = utc
        }

        return interviews.map { interview ->
            val day = interview.startDate.substringBefore('T')
            val date = input.parse(day, ParsePosition(0))?.takeIf { input.format(it) == day }
            Content.HistoryItem(
                id = interview.id,
                date = date?.let { output.format(it) },
                number = interview.number,
                correctAnswers = interview.correctAnswers,
                incorrectAnswers = interview.incorrectAnswers,
            )
        }
    }
}

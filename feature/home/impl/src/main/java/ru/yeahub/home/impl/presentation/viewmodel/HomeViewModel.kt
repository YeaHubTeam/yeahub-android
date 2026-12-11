package ru.yeahub.home.impl.presentation.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import retrofit2.HttpException
import ru.yeahub.home.impl.domain.usecase.GetHomeActiveTrainingUseCase
import ru.yeahub.home.impl.domain.usecase.GetHomeCollectionsUseCase
import ru.yeahub.home.impl.domain.usecase.GetHomeInterviewHistoryUseCase
import ru.yeahub.home.impl.domain.usecase.GetHomeInterviewStatsUseCase
import ru.yeahub.home.impl.domain.usecase.GetHomeQuestionsUseCase
import ru.yeahub.home.impl.presentation.mapper.toUiModel
import ru.yeahub.home.impl.presentation.state.HomeScreenState
import java.io.IOException

class HomeViewModel(
    private val getQuestions: GetHomeQuestionsUseCase,
    private val getCollections: GetHomeCollectionsUseCase,
    private val getActiveTraining: GetHomeActiveTrainingUseCase,
    private val getInterviewHistory: GetHomeInterviewHistoryUseCase,
    private val getInterviewStats: GetHomeInterviewStatsUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow(
        HomeScreenState.Content(
            training = null,
            interviewStats = null,
            questions = emptyList(),
            interviewHistory = emptyList(),
            collections = emptyList(),
        )
    )
    val state: StateFlow<HomeScreenState> = _state.asStateFlow()

    init {
        loadSection("вопросы") {
            val questions = getQuestions().map { it.toUiModel() }
            _state.update { it.copy(questions = questions) }
        }

        loadSection("коллекции") {
            val collections = getCollections().map { it.toUiModel() }
            _state.update { it.copy(collections = collections) }
        }

        loadSection("тренажёр") {
            val training = getActiveTraining().toUiModel()
            _state.update { it.copy(training = training) }
        }

        loadSection("история собеседований") {
            val history = getInterviewHistory().map { it.toUiModel() }
            _state.update { it.copy(interviewHistory = history) }
        }

        loadSection("статистика") {
            val stats = getInterviewStats().toUiModel()
            _state.update { it.copy(interviewStats = stats) }
        }
    }

    private fun loadSection(
        name: String,
        load: suspend () -> Unit,
    ) {
        viewModelScope.launch {
            try {
                load()
            } catch (e: IOException) {
                Log.e("HomeViewModel", "Ошибка соединения при загрузке блока «$name»", e)
            } catch (e: HttpException) {
                Log.e("HomeViewModel", "Не удалось загрузить блок «$name»", e)
            }
        }
    }
}

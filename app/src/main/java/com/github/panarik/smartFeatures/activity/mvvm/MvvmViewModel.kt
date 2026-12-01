package com.github.panarik.smartFeatures.activity.mvvm

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.github.panarik.smartFeatures.activity.mvvm.model.MvvmChatModel

/**
 * ViewModel в MVVM.
 *
 * Отличия от Presenter (MVP):
 *  - не держит ссылку на View и ничего о ней не знает;
 *  - не вызывает методы View, а публикует неизменяемый [MvvmUiState] в [LiveData];
 *  - подписчиков у состояния может быть несколько или ни одного.
 *
 * ViewModel переживает поворот экрана: Activity пересоздаётся,
 * а состояние чата сохраняется.
 */
class MvvmViewModel : ViewModel() {

    private val model = MvvmChatModel()

    private val _uiState = MutableLiveData(MvvmUiState())
    val uiState: LiveData<MvvmUiState> = _uiState

    /**
     * Событие от View: пользователь нажал "Отправить".
     */
    fun onSendMessage(text: String) {
        val history = model.addMessage(text) ?: return
        _uiState.value = MvvmUiState(
            messages = history,
            messagesCount = history.size,
        )
    }
}

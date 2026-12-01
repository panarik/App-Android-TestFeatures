package com.github.panarik.smartFeatures.activity.mvvm.model

/**
 * Model в MVVM: хранит историю сообщений и бизнес-правила.
 * Ничего не знает ни о View, ни о ViewModel.
 */
class MvvmChatModel {

    private val history = mutableListOf<String>()

    /**
     * Бизнес-правило: пустые сообщения не сохраняем.
     * @return обновлённую историю, если сообщение принято, иначе null.
     */
    fun addMessage(text: String): List<String>? {
        if (text.isBlank()) return null
        history.add(text)
        return history.toList()
    }

    fun getHistory(): List<String> = history.toList()
}

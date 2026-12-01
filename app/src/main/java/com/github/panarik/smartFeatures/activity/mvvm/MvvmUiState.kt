package com.github.panarik.smartFeatures.activity.mvvm

/**
 * Иммутабельный снимок экрана чата.
 * View получает UiState целиком и просто перерисовывается.
 */
data class MvvmUiState(
    val messages: List<String> = emptyList(),
    val messagesCount: Int = 0,
)

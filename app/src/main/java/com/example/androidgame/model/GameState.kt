package com.example.androidgame.model

data class GameState(
    val playerName: String = "",
    val cards: List<MemoryCard> = emptyList(),
    val flippedCardIds: List<Int> = emptyList(),
    val attempts: Int = 0,
    val isGameOver: Boolean = false
)

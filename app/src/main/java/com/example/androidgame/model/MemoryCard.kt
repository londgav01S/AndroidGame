package com.example.androidgame.model

data class MemoryCard(
    val id: Int,
    val iconId: Int,
    val isFaceUp: Boolean = false,
    val isMatched: Boolean = false
)

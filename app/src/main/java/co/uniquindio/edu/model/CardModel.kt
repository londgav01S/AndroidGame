package co.uniquindio.edu.model

data class CardModel(
    val id: Int,
    val value: Int,
    val isFlipped: Boolean = false,
    val isMatched: Boolean = false
)
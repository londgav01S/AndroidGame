package com.example.androidgame.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.androidgame.model.GameState
import com.example.androidgame.model.MemoryCard
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class GameViewModel : ViewModel() {

    private val _state = MutableStateFlow(GameState())
    val state: StateFlow<GameState> = _state.asStateFlow()

    private val iconIdentifiers = listOf(1, 2, 3, 4, 5, 6, 7, 8)

    init {
        initGame()
    }

    fun initGame() {
        val allCards = (iconIdentifiers + iconIdentifiers).shuffled().mapIndexed { index, iconId ->
            MemoryCard(
                id = index,
                iconId = iconId,
                isFaceUp = false,
                isMatched = false
            )
        }
        _state.update {
            it.copy(
                cards = allCards,
                flippedCardIds = emptyList(),
                attempts = 0,
                isGameOver = false
            )
        }
    }

    fun setPlayerName(name: String) {
        _state.update { it.copy(playerName = name) }
    }

    fun onCardClicked(cardId: Int) {
        val currentState = _state.value

        if (currentState.isGameOver || currentState.flippedCardIds.size >= 2) return

        val clickedCard = currentState.cards.find { it.id == cardId }
        if (clickedCard == null || clickedCard.isFaceUp || clickedCard.isMatched) return

        val newFlippedIds = currentState.flippedCardIds + cardId
        
        val updatedCards = currentState.cards.map {
            if (it.id == cardId) it.copy(isFaceUp = true) else it
        }

        _state.update {
            it.copy(
                cards = updatedCards,
                flippedCardIds = newFlippedIds
            )
        }

        if (newFlippedIds.size == 2) {
            checkMatch(newFlippedIds)
        }
    }

    private fun checkMatch(flippedIds: List<Int>) {
        viewModelScope.launch {
            val currentState = _state.value
            val card1 = currentState.cards.find { it.id == flippedIds[0] }!!
            val card2 = currentState.cards.find { it.id == flippedIds[1] }!!

            // Increase attempts once a pair is checked
            _state.update { it.copy(attempts = it.attempts + 1) }

            if (card1.iconId == card2.iconId) { // Match
                _state.update { state ->
                    val matchedCards = state.cards.map {
                        if (it.id in flippedIds) it.copy(isMatched = true) else it
                    }
                    val gameOver = matchedCards.all { it.isMatched }
                    state.copy(
                        cards = matchedCards,
                        flippedCardIds = emptyList(),
                        isGameOver = gameOver
                    )
                }
            } else { // No mach
                delay(1000) // Small delay before hiding incorrect cards
                
                _state.update { state ->
                    val hiddenCards = state.cards.map {
                        if (it.id in flippedIds) it.copy(isFaceUp = false) else it
                    }
                    state.copy(
                        cards = hiddenCards,
                        flippedCardIds = emptyList()
                    )
                }
            }
        }
    }
}

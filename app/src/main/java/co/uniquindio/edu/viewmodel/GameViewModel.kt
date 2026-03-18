package co.uniquindio.edu.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.uniquindio.edu.model.CardModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class GameState(
    val playerName: String = "",
    val cards: List<CardModel> = emptyList(),
    val firstSelectedCard: CardModel? = null,
    val secondSelectedCard: CardModel? = null,
    val moves: Int = 0,
    val isGameOver: Boolean = false,
    val isProcessing: Boolean = false
)

class GameViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(GameState())
    val uiState: StateFlow<GameState> = _uiState.asStateFlow()

    fun setPlayerName(name: String) {
        _uiState.update { it.copy(playerName = name) }
    }

    fun startGame() {
        val values = (1..8).toList()
        val cardValues = (values + values).shuffled()
        val newCards = cardValues.mapIndexed { index, value ->
            CardModel(id = index, value = value)
        }
        _uiState.update { 
            it.copy(
                cards = newCards,
                moves = 0,
                isGameOver = false,
                firstSelectedCard = null,
                secondSelectedCard = null,
                isProcessing = false
            )
        }
    }

    fun onCardClicked(card: CardModel) {
        val currentState = _uiState.value
        
        if (currentState.isProcessing || card.isFlipped || card.isMatched) return
        if (card.id == currentState.firstSelectedCard?.id) return

        if (currentState.firstSelectedCard == null) {
            // First card selected
            _uiState.update { state ->
                state.copy(
                    firstSelectedCard = card,
                    cards = state.cards.map { 
                        if (it.id == card.id) it.copy(isFlipped = true) else it 
                    }
                )
            }
        } else if (currentState.secondSelectedCard == null) {
            // Second card selected
            _uiState.update { state ->
                state.copy(
                    secondSelectedCard = card,
                    moves = state.moves + 1,
                    cards = state.cards.map { 
                        if (it.id == card.id) it.copy(isFlipped = true) else it 
                    },
                    isProcessing = true
                )
            }
            checkMatch()
        }
    }

    private fun checkMatch() {
        viewModelScope.launch {
            delay(1000)
            val currentState = _uiState.value
            val first = currentState.firstSelectedCard
            val second = currentState.secondSelectedCard

            if (first != null && second != null) {
                if (first.value == second.value) {
                    // Match found
                    _uiState.update { state ->
                        val updatedCards = state.cards.map {
                            if (it.id == first.id || it.id == second.id) {
                                it.copy(isMatched = true)
                            } else it
                        }
                        state.copy(
                            cards = updatedCards,
                            firstSelectedCard = null,
                            secondSelectedCard = null,
                            isProcessing = false,
                            isGameOver = updatedCards.all { it.isMatched }
                        )
                    }
                } else {
                    // No match
                    _uiState.update { state ->
                        state.copy(
                            cards = state.cards.map {
                                if (it.id == first.id || it.id == second.id) {
                                    it.copy(isFlipped = false)
                                } else it
                            },
                            firstSelectedCard = null,
                            secondSelectedCard = null,
                            isProcessing = false
                        )
                    }
                }
            }
        }
    }
}
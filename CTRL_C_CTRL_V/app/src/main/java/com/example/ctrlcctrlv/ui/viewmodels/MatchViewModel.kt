package com.example.ctrlcctrlv.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ctrlcctrlv.data.model.InteractionResult
import com.example.ctrlcctrlv.data.model.RobotProfile
import com.example.ctrlcctrlv.data.repository.MatchRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class MatchUiState(
    val currentDiscovery: RobotProfile? = null,
    val isDiscovering: Boolean = true,
    val savedMatches: List<RobotProfile> = emptyList(),
    val latestInteraction: InteractionResult? = null
)

class MatchViewModel : ViewModel() {
    private val repository = MatchRepository()

    private val _uiState = MutableStateFlow(MatchUiState())
    val uiState: StateFlow<MatchUiState> = _uiState.asStateFlow()

    init {
        findNextMatch()
    }

    fun findNextMatch() {
        _uiState.update { it.copy(isDiscovering = true, latestInteraction = null) }
        viewModelScope.launch {
            val robot = repository.discoverNewRobot()
            _uiState.update { it.copy(currentDiscovery = robot, isDiscovering = false) }
        }
    }

    fun attemptConnection() {
        val currentRobot = _uiState.value.currentDiscovery ?: return
        
        viewModelScope.launch {
            val interaction = repository.connectWithRobot()
            
            // If interaction passed, save it to the list
            if (interaction?.isMatch == true) {
                _uiState.update { state ->
                    state.copy(
                        savedMatches = state.savedMatches + currentRobot,
                        latestInteraction = interaction
                    )
                }
            } else {
                _uiState.update { state ->
                    state.copy(latestInteraction = interaction)
                }
            }
        }
    }

    fun clearInteraction() {
        _uiState.update { it.copy(latestInteraction = null) }
        findNextMatch()
    }
}

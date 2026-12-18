package com.example.findgames.ui.theme

import androidx.lifecycle.ViewModel
import com.example.findgames.data.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class FindGamesViewModel : ViewModel() {

    private val _pcSpecs = MutableStateFlow(PcSpecs())
    val pcSpecs: StateFlow<PcSpecs> = _pcSpecs.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _searchResults = MutableStateFlow<List<Game>>(emptyList())
    val searchResults: StateFlow<List<Game>> = _searchResults.asStateFlow()

    private val _history = MutableStateFlow<List<Game>>(emptyList())
    val history: StateFlow<List<Game>> = _history.asStateFlow()

    fun updatePcSpecs(specs: PcSpecs) {
        _pcSpecs.value = specs
    }

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
    }

    fun search() {
        _searchResults.value = GameRepository.search(_searchQuery.value)
    }

    fun addToHistory(game: Game) {
        val current = _history.value.toMutableList()
        if (!current.any { it.id == game.id }) {
            current.add(0, game)
            _history.value = current.take(15)
        }
    }

    fun getCompatibility(game: Game): Compatibility {
        return CompatibilityChecker.check(game, _pcSpecs.value)
    }
}
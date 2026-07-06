package rj.periodictable.ui.home

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import rj.periodictable.data.Element
import rj.periodictable.data.ElementRepository

class HomeViewModel : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _searchResults = MutableStateFlow<List<Element>>(emptyList())
    val searchResults: StateFlow<List<Element>> = _searchResults.asStateFlow()

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
        _searchResults.value = if (query.isBlank()) emptyList() else ElementRepository.searchElements(query)
    }

    fun getRecentElements(): List<Element> = ElementRepository.getAllElements().take(10)
}

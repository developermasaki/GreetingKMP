package com.example.greetingkmp.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.greetingkmp.domain.Greeting
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * メイン画面のViewModel
 */
class MainViewModel: ViewModel() {
    val greetingList: StateFlow<List<String>>
        field = MutableStateFlow<List<String>>(emptyList())

    init {
        viewModelScope.launch {
            Greeting().greet().collect { greeting ->
                greetingList.update { currentList ->
                    currentList + greeting
                }
            }
        }
    }
}
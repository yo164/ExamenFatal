package com.turingalan.examen.ui.results

import androidx.lifecycle.ViewModel
import com.turingalan.examen.data.model.Book
import com.turingalan.examen.data.repository.BookInMemoryRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class ResultListViewModel @Inject constructor(
    private val resultados: BookInMemoryRepository
): ViewModel() {

    private val _uiState = MutableStateFlow<Book?>(null)

    val uiState: StateFlow<Book?> = _uiState.asStateFlow()



}
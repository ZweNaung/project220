package com.example.project220

import com.example.project220.domain.FilmItemModel

sealed interface FilmUiState {
    object Loading : FilmUiState // ဒေတာ ဆွဲနေတုန်း
    data class Success(val films: List<FilmItemModel>) : FilmUiState // ဒေတာရပြီ
    data class Error(val message: String) : FilmUiState // Error တက်သွားတယ်
}
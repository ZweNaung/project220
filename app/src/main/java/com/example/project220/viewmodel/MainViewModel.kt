package com.example.project220.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.project220.FilmUiState
import com.example.project220.domain.FilmItemModel
import com.example.project220.repository.MainRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn


class MainViewModel(private val repository: MainRepository) : ViewModel() {

    val upcomingUiState: StateFlow<FilmUiState> = repository.loadUpcoming()
        .map<List<FilmItemModel>, FilmUiState> { data ->
            // ၁။ ဒေတာ အောင်မြင်စွာ ရလာရင် Success State ပြောင်းမယ်
            FilmUiState.Success(data)
        }
        .onStart {
            // ၂။ ဒေတာ စမဆွဲခင် (Flow စတာနဲ့) Loading State ကို အရင်ထုတ်ပေးမယ်
            emit(FilmUiState.Loading)
        }
        .catch { exception ->
            // ၃။ ကွန်ရက် သို့မဟုတ် Firebase ဘက်က အမှားတစ်ခုခုရှိရင် Error State ပြောင်းမယ်
            emit(FilmUiState.Error(exception.message ?: "အမည်မသိ အမှားတစ်ခု ဖြစ်ပွားခဲ့သည်"))
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = FilmUiState.Loading // ကနဦးတန်ဖိုးကို Loading ပေးထားမယ်
        )


    val items: StateFlow<List<FilmItemModel>> = repository.loadItems()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
}
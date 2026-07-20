package com.example.project220

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.project220.domain.FilmItemModel
import com.example.project220.viewmodel.MainViewModel

@Composable
fun UpcomingScreen(
    viewModel: MainViewModel,
    modifier: Modifier = Modifier
) {
    // ၁။ StateFlow ထဲက data ကို Compose State အဖြစ် lifecycle-aware ဖြစ်ဖြစ် ပြောင်းလဲဖတ်ရှုခြင်း
    val uiState by viewModel.upcomingUiState.collectAsStateWithLifecycle()

    // Modifier ကို လက်ခံပြီး Box နဲ့ အုပ်ပေးထားပါတယ် (Loading တို့ Text တို့ အလယ်မှာ ပေါ်ချင်လို့ပါ)
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        // ၂။ လက်ရှိ State ပေါ်မူတည်ပြီး UI ကို when နဲ့ ခွဲထုတ်ပြသခြင်း
        when (val state = uiState) {
            is FilmUiState.Loading -> {
                // ဒေတာဆွဲနေတုန်း Loading လည်နေမယ့် Component
                CircularProgressIndicator()
            }
            is FilmUiState.Success -> {
                if (state.films.isEmpty()) {
                    Text(text = "လာမည့်ရုပ်ရှင်များ မရှိသေးပါ")
                } else {
                    // ဒေတာရပြီဖြစ်လို့ List နဲ့ ပတ်ပြီး ပြသခြင်း
                    FilmList(films = state.films)
                }
            }
            is FilmUiState.Error -> {
                // Error တက်ရင် စာသားပြခြင်း
                Text(text = "အမှားတစ်ခုရှိနေပါသည်- ${state.message}")
            }
        }
    }
}

@Composable
fun FilmList(films: List<FilmItemModel>) {
    // RecyclerView အစား ဂျက်ပက်ကွန်းပို့စ်ရဲ့ LazyColumn ကို သုံးထားပါတယ်
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        items(films) { film ->
            // ဒီနေရာမှာ သင့် FilmItemModel ထဲက သက်ဆိုင်ရာ field ကို ထုတ်ပြပါ (ဥပမာ- Title)
            // ရုပ်ရှင် Card ဒီဇိုင်းကို ဒီနေရာမှာ စိတ်ကြိုက်ပြင်ဆင်နိုင်ပါတယ်
            Text(text = "🎬 ${film.title}")
        }
    }
}
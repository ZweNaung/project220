package com.example.project220.domain

import kotlinx.serialization.Serializable

@Serializable
data class FilmItemModel(
    var title: String = "",
    var description: String = "",
    var poster: String = "",
    var time: String = "",
    var tailer: String = "",
    var imdb: String = "",
    var year: String = "",
    var price: Double=0.0,
    var genre: ArrayList<String> = ArrayList(),
    var casts: ArrayList<CastModel> = ArrayList()
)

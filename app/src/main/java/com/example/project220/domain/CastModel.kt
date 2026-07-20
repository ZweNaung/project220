package com.example.project220.domain

import kotlinx.serialization.Serializable

@Serializable
data class CastModel(
    var picUrl : String = "" ,
    var actor: String = ""
)

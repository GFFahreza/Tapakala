package com.tapakala.app.model

import com.google.firebase.Timestamp

data class Story(
    val title: String = "",
    val description: String = "",
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val imageUrl: String = "",
    val category: String = "",
    val city: String = "",
    val author: String = "",
    val createdAt: Timestamp? = null
)
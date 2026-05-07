package com.cinelog.app.data.model

/**
 * DATA CLASS - representa os dados de um filme no app.
 * Kotlin gera automaticamente equals(), hashCode(), toString() e copy().
 * É usada para transferir dados entre camadas (UI ↔ ViewModel ↔ Room).
 */
data class Movie(
    val id: Long = 0,
    val title: String,
    val year: Int,
    val genre: String,
    val director: String,
    val synopsis: String,
    val posterUrl: String = "",
    val myRating: Float = 0f,      // nota do usuário (0 a 5)
    val watched: Boolean = false,
    val favorite: Boolean = false,
    val addedAt: Long = System.currentTimeMillis()
)

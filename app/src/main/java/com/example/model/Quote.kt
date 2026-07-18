package com.example.model

/**
 * Model representing a single quote.
 */
data class Quote(
    val id: Int,
    val text: String,
    val author: String,
    val category: String = "Inspirational"
)

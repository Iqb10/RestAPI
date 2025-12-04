package com.iqb.prak7_313

data class Book(
    val id: String,
    val title: String,
    val originalTitle: String?,
    val releaseDate: String,
    val description: String,
    val pages: Int,
    val cover: String
)
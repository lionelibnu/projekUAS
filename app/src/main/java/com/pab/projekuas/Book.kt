package com.pab.projekuas

data class Book(
    val imageRes: Int,
    val title: String,
    val genre: String,
    val rating: String,
    val author: String = "",
    val page: String = "",
    val description: String = ""

)

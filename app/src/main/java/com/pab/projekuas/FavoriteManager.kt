package com.pab.projekuas

object FavoriteManager {
    private val favoriteBooks = mutableListOf<Book>()

    fun add(book: Book){
        if (!favoriteBooks.contains(book)){
            favoriteBooks.add(book)
        }
    }
    fun getAll(): List<Book> = favoriteBooks.toList()

    }



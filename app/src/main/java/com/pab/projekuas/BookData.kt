package com.pab.projekuas

import android.content.Context

object BookData {
    fun getBooks(context: Context): List<Book>{
        val imageRes = context.resources.obtainTypedArray(R.array.cover_buku)
        val titles = context.resources.getStringArray(R.array.judul_buku)
        val authors = context.resources.getStringArray(R.array.pengarang_buku)
        val genres = context.resources.getStringArray(R.array.genre_buku)
        val ratings = context.resources.getStringArray(R.array.rate_buku)
        val pages = context.resources.getStringArray(R.array.jumlah_halaman)
        val descriptions = context.resources.getStringArray(R.array.deskripsi_buku)

        val list = mutableListOf<Book>()
        for (i in titles.indices){
            list.add(
                Book(

                    imageRes.getResourceId(i, -1),
                    titles[i],
                    authors[i],
                    genres[i],
                    ratings[i],
                    pages[i],
                    descriptions[i]
                )
            )
        }

        return list

    }

}
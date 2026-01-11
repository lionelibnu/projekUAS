package com.pab.projekuas

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class BookAdapter(private var books: List<Book>) :
    RecyclerView.Adapter<BookAdapter.BookViewHolder>() {

    inner class BookViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val rate: TextView = itemView.findViewById(R.id.tvrate)
        val cover: ImageView = itemView.findViewById(R.id.ivCover)
        val tvTitle: TextView = itemView.findViewById(R.id.tvTitle)
        val tvGenre: TextView = itemView.findViewById(R.id.tvGenre)
    }

    override fun getItemCount(): Int = books.size

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_buku, parent, false)
        return BookViewHolder(view)
    }

    fun updateData(newBooks: List<Book>) {
        books = newBooks
        notifyDataSetChanged()
    }

    override fun onBindViewHolder(holder: BookViewHolder, position: Int) {
        val book = books[position]
        holder.cover.setImageResource(book.imageRes)
        holder.tvTitle.text = book.title
        holder.tvGenre.text = book.genre
        holder.rate.text = book.rating

        holder.itemView.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, DetailMenu::class.java)
            intent.putExtra("cover", book.imageRes)
            intent.putExtra("judul", book.title)
            intent.putExtra("genre", book.genre)
            intent.putExtra("rating", book.rating)
            intent.putExtra("pengarang", book.author)
            intent.putExtra("Halaman", book.page)
            intent.putExtra("deskripsi", book.description)
            context.startActivity(intent)
        }


    }}
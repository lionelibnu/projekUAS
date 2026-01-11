package com.pab.projekuas

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Spinner
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MenuFragment : Fragment() {
    private lateinit var bookAdapter: BookAdapter
    private lateinit var allBooks: List<Book>
    private lateinit var rvMenu: RecyclerView

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Hanya panggil inflate satu kali
        return inflater.inflate(R.layout.fragment_menu, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Inisialisasi View
        val spinner = view.findViewById<Spinner>(R.id.spinnerGenre)
        rvMenu = view.findViewById(R.id.menu)
        rvMenu.setHasFixedSize(true)

        // Ambil data dan pasang adapter
        allBooks = getListBook()
        bookAdapter = BookAdapter(allBooks)
        rvMenu.layoutManager = GridLayoutManager(requireContext(), 2)
        rvMenu.adapter = bookAdapter

        // Konfigurasi Spinner
        val genres = listOf("Semua", "Drama", "Romantis", "Fantasi", "Motivasi", "Religi", "Fiksi","Fiksi Ilmiah")
        spinner.adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            genres
        )



        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>, view: View?, position: Int, id: Long
            ) {
                val selectedGenre = genres[position]
                filterBooks(selectedGenre)
            }

            override fun onNothingSelected(parent: AdapterView<*>) {}
        }
    }

    private fun filterBooks(genre: String) {
        if (genre == "Semua") {
            bookAdapter.updateData(allBooks)
        } else {
            val filtered = allBooks.filter { it.genre == genre }
            bookAdapter.updateData(filtered)
        }
    }

    private fun getListBook(): ArrayList<Book> {
        val dataphoto = resources.obtainTypedArray(R.array.cover_buku)
        val judulbuku = resources.getStringArray(R.array.judul_buku)
        val genre = resources.getStringArray(R.array.genre_buku)
        val rating = resources.getStringArray(R.array.rate_buku)
        val author = resources.getStringArray(R.array.pengarang_buku)
        val page = resources.getStringArray(R.array.jumlah_halaman)
        val deskripsi = resources.getStringArray(R.array.deskripsi_buku)

        val listMenu = ArrayList<Book>()

        for (i in judulbuku.indices) {
            val buku = Book(
                dataphoto.getResourceId(i, -1),
                judulbuku[i],
                genre[i],
                rating[i],
                author.getOrElse(i) { "" },
                page.getOrElse(i) { "" },
                deskripsi.getOrElse(i) { "" }
            )
            listMenu.add(buku)
        }
        dataphoto.recycle()
        return listMenu
    }
}
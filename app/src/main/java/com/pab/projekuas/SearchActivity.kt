package com.pab.projekuas

import android.os.Bundle
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.util.Locale

class SearchActivity : AppCompatActivity() {

    private lateinit var rvSearch: RecyclerView
    private lateinit var searchView: SearchView
    private lateinit var adapter: BookAdapter
    private val list = ArrayList<Book>() // Data Master (Semua Menu)
    private val filteredList = ArrayList<Book>() // Data Hasil Filter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_search)

        val btnBack = findViewById<ImageView>(R.id.btnkembali)
        btnBack.setOnClickListener {
            finish()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // 1. Inisialisasi View
        rvSearch = findViewById(R.id.rvSearch)
        searchView = findViewById(R.id.searchView)

        // 2. Siapkan RecyclerView & Adapter
        rvSearch.layoutManager = GridLayoutManager(this, 2)

        // Kita menggunakan filteredList untuk adapter, agar tampilan berubah saat difilter
        adapter = BookAdapter(filteredList)
        rvSearch.adapter = adapter

        // 3. Ambil Data (Sama seperti di MenuFragment)
        loadData()

        // 4. Logika Pencarian
        setupSearchView()
    }

    private fun loadData() {
        val dataphoto = resources.obtainTypedArray(R.array.cover_buku)
        val judulbuku = resources.getStringArray(R.array.judul_buku)
        val genre = resources.getStringArray(R.array.genre_buku)
        val rating = resources.getStringArray(R.array.rate_buku)
        val author = resources.getStringArray(R.array.pengarang_buku)
        val page = resources.getStringArray(R.array.jumlah_halaman)
        val deskripsi = resources.getStringArray(R.array.deskripsi_buku)

        list.clear()
        for (i in judulbuku.indices) {
            val menu = Book(
                dataphoto.getResourceId(i, -1),
                judulbuku[i],
                genre[i],
                rating[i],
                author[i],
                page[i],
                deskripsi[i],

            )
            list.add(menu)
        }
        dataphoto.recycle()

        // Awalnya tampilkan semua data
        filteredList.addAll(list)
        adapter.notifyDataSetChanged()
    }

    private fun setupSearchView() {
        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                filter(newText)
                return true
            }
        })
    }

    private fun filter(text: String?) {
        val query = text?.lowercase(Locale.getDefault()) ?: ""
        filteredList.clear()

        if (query.isEmpty()) {
            // Jika pencarian kosong, tampilkan semua lagi
            filteredList.addAll(list)
        } else {
            // Loop data master, cari yang cocok
            for (item in list) {
                if (item.title.lowercase(Locale.getDefault()).contains(query)) {
                    filteredList.add(item)
                }
            }
        }

        // Beritahu adapter data berubah
        if (filteredList.isEmpty()) {
            Toast.makeText(this, "Data tidak ditemukan", Toast.LENGTH_SHORT).show()
        }
        adapter.notifyDataSetChanged()
    }
}
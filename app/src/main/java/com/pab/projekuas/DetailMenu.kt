package com.pab.projekuas

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class DetailMenu : AppCompatActivity() {



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detail_menu)

        val nama = intent.getStringExtra("judul") ?: ""
        val jenis = intent.getStringExtra("genre") ?: ""
        val author = intent.getStringExtra("pengarang") ?: ""
        val deskripsi = intent.getStringExtra("deskripsi") ?: ""
        val imageRes = intent.getIntExtra("cover", 0)
        val jmlhalaman = intent.getStringExtra("Halaman") ?: ""
        val rating1 = intent.getStringExtra("rating") ?: ""

        val favorite = findViewById<ImageView>(R.id.bookmark)


        val btnBack = findViewById<ImageView>(R.id.ic_back)
        val cover = findViewById<ImageView>(R.id.detailcover)
        val judul = findViewById<TextView>(R.id.title)
        val genre = findViewById<TextView>(R.id.detailgenre)
        val pengarang = findViewById<TextView>(R.id.author)
        val rate = findViewById<TextView>(R.id.detailrating)
        val desc = findViewById<TextView>(R.id.detaildeskripsi)
        val halaman = findViewById<TextView>(R.id.detailhalaman)


        favorite.setOnClickListener {
            val currentBook = Book(
                imageRes,
                nama,
                jenis,
                rating1,
                author,
                jmlhalaman,
                deskripsi
            )
            FavoriteManager.add(currentBook)
            Toast.makeText(this, "Ditambahkan ke Favorit", Toast.LENGTH_SHORT).show()

        }



        btnBack.setOnClickListener {
            finish()
        }





        // Set data ke UI
        judul.text = nama
        genre.text = jenis
        pengarang.text = author
        desc.text = deskripsi
        halaman.text = jmlhalaman
        rate.text = rating1


        if (imageRes != 0) {
            cover.setImageResource(imageRes)
        }

        val btnshare = findViewById<ImageView>(R.id.ic_share)
        btnshare.setOnClickListener {
            // JANGAN ambil intent getParcelableExtra lagi.
            // Gunakan variabel yang sudah diambil di atas.

            val shareText = """
                Cek Menu Ini Sekarang!
                Nama: $nama
                Genre: $jenis
                Pengarang: $author
                Rating: $rating1
                Deskripsi: $deskripsi
                jumlah Halaman: $jmlhalaman
            """.trimIndent()

            val shareIntent = Intent().apply {
                action = Intent.ACTION_SEND
                putExtra(Intent.EXTRA_TEXT, shareText)
                type = "text/plain"
            }

            startActivity(Intent.createChooser(shareIntent, "Bagikan melalui"))
        }


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
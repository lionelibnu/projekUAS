package com.pab.projekuas

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class RegisterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_register)

        val btnSimpan = findViewById<Button>(R.id.btn_register)
        val edtemail = findViewById<EditText>(R.id.edtemail)
        val edtpassword = findViewById<EditText>(R.id.edtpassword)
        val etnamalengkap = findViewById<EditText>(R.id.namalengkap)
        val login = findViewById<TextView>(R.id.login)

        btnSimpan.setOnClickListener{
            val edtemail = edtemail.text.toString()
            val edtpassword = edtpassword.text.toString()
            val etnamalengkap = etnamalengkap.text.toString()

            if (edtemail.isNotEmpty() && edtpassword.isNotEmpty() && etnamalengkap.isNotEmpty()){
                Toast.makeText(this, "Registrasi Akun Berhasil", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, LoginActivity::class.java)
                startActivity(intent)
                finish()
            } else {
                Toast.makeText(this, "Lengkapi Semua Form", Toast.LENGTH_SHORT).show()
            }

        }

        login.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
        }


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
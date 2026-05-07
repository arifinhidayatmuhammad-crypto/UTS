package com.example.tugasweek5

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // FIX 2: Terima data dari MainActivity dan tampilkan
        val nama = intent.getStringExtra("EXTRA_NAMA")
        val email = intent.getStringExtra("EXTRA_EMAIL")
        val jk = intent.getStringExtra("EXTRA_JK")
        val hobi = intent.getStringExtra("EXTRA_HOBI")
        val pekerjaan = intent.getStringExtra("EXTRA_PEKERJAAN")

        // Tampilkan data jika ada (dari MainActivity)
        if (nama != null) {
            val tvWelcome = findViewById<TextView>(R.id.tvWelcome)
            tvWelcome.text = "Selamat datang, $nama!\nEmail: $email\nJenis Kelamin: $jk\nHobi: $hobi\nPekerjaan: $pekerjaan"
        }

        val btnGoToRegister = findViewById<Button>(R.id.btnGoToRegister)
        btnGoToRegister.setOnClickListener {
            val intent = Intent(this, SeminarRegistrationActivity::class.java)
            startActivity(intent)
        }
    }
}
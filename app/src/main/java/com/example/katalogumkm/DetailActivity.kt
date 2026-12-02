package com.example.katalogumkm

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detail)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val tvDetailNama: TextView = findViewById(R.id.tvDetailNama)
        val tvDetailHarga: TextView = findViewById(R.id.tvDetailHarga)
        val tvDetailStok: TextView = findViewById(R.id.tvDetaiilStok)
        val btnKembali: Button = findViewById(R.id.btnKembali)

        val nama = intent.getStringExtra("EXTRA_NAMA") ?:"-"
        val harga = intent.getDoubleExtra("EXTRA_HARGA",0.0)
        val stok = intent.getIntExtra("EXTRA_STOK",0)

        tvDetailNama.text = "Nama:$nama"
        tvDetailHarga.text = "Harga:$harga"
        tvDetailStok.text = "Stok:$stok"

        btnKembali.setOnClickListener {
            finish()
        }
    }
}
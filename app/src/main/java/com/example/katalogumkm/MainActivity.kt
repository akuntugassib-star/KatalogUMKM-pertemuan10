package com.example.katalogumkm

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
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val etNamaProduk: EditText = findViewById(R.id.etNamaProduk)
        val btnTampilkan: Button = findViewById(R.id.btnTampilkan)
        val tvHasil: TextView = findViewById(R.id.tvHasil)

        btnTampilkan.setOnClickListener {
            val namaDiketik = etNamaProduk.text.toString()
            tvHasil.text = "Produk dipilih: $namaDiketik"
        }
        val btnBukaDetail: Button = findViewById(R.id.btnBukaDetail)

        btnBukaDetail.setOnClickListener {
            val namaDiketik = etNamaProduk.text.toString()

            if (namaDiketik.isEmpty()){
                Toast.makeText(this, "Isi nama produk Dulu",
                Toast.LENGTH_SHORT).show()
            } else {
                val intent = Intent(this, DetailActivity::class.java)
                intent.putExtra("EXTRA_NAMA",namaDiketik)
                startActivity(intent)
            }
        }

        val rvProduk: RecyclerView = findViewById(R.id.rvProduk)
        val daftarProduk = listOf(
            Produk("Keripik Singkong", 12000.0, 3),
            Produk("Kopi Batusangkar", 25000.0, 20),
            Produk("Kain Songket", 350000.0, 5)
        )

        rvProduk.layoutManager = LinearLayoutManager(this)
        rvProduk.adapter = ProdukAdapter(daftarProduk){produk ->
            intent.putExtra("EXTRA_NAMA", produk.nama)
            intent.putExtra("EXTRA_HARGA",produk.harga)
            intent.putExtra("EXTRA_STOK",produk.stok)
            startActivity(intent)
        }



        rvProduk.adapter = ProdukAdapter(daftarProduk) { produk ->
            // 1. Buat intent baru yang mengarah ke DetailActivity
            val intentDetail = Intent(this, DetailActivity::class.java)

            // 2. Masukkan data produk ke dalam intent baru tersebut
            intentDetail.putExtra("EXTRA_NAMA", produk.nama)
            intentDetail.putExtra("EXTRA_HARGA", produk.harga)
            intentDetail.putExtra("EXTRA_STOK", produk.stok)

            // 3. Jalankan aktivitas baru
            startActivity(intentDetail)
        }
        val tvSelamatDatang: TextView =
            findViewById(R.id.tvSelamatDatang)
        val btnKeluar: Button = findViewById(R.id.btnKeluar)
        val usernameLogin =
            intent.getStringExtra("EXTRA_USERNAME") ?: "Pengguna"
        tvSelamatDatang.text = "Selamat datang, $usernameLogin"
        btnKeluar.setOnClickListener {
            val intentLogin = Intent(this, LoginActivity::class.java)
            startActivity(intentLogin)
            finish()
        }

    }
}
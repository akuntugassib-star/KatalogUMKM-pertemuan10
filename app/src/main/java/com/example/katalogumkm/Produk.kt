package com.example.katalogumkm

class Produk(val nama: String, val harga: Double, var stok: Int) {
    fun infoProduk(): String {
        return "$nama - Rp$harga (stok: $stok)"
    }

    fun tambahStok(jumlah: Int) {
        stok = stok + jumlah
    }
}
package com.example.katalogumkm

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ProdukAdapter(
    private val daftar: List<Produk>,
    private val onItemClick: (Produk) -> Unit
) : RecyclerView.Adapter<ProdukAdapter.ProdukViewHolder>(){

    class ProdukViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvNama: TextView = itemView.findViewById(R.id.tvNamaProduk)
        val tvDetail: TextView = itemView.findViewById(R.id.tvDetailProduk)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProdukViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_produk, parent, false)
        return ProdukViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProdukViewHolder, position: Int) {
        val produk = daftar[position]
        holder.tvNama.text = produk.nama
        holder.tvDetail.text = "Rp${produk.harga} | stok: ${produk.stok}"
        holder.itemView.setOnClickListener { onItemClick(produk) }
    }

    override fun getItemCount(): Int = daftar.size
}
package com.example.dev_bengbeng

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

data class LaporanModel(
    val judul: String,
    val detail: String,
    val tanggal: String,
    val id: Long? = null
)

class LaporanAdapter(
    private val listLaporan: List<LaporanModel>,
    private val onItemClick: ((LaporanModel) -> Unit)? = null
) : RecyclerView.Adapter<LaporanAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvJudul: TextView = view.findViewById(R.id.tvJudulLaporan)
        val tvDetail: TextView = view.findViewById(R.id.tvDetailLaporan)
        val tvTanggal: TextView = view.findViewById(R.id.tvTanggalLaporan)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_laporan, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = listLaporan[position]
        holder.tvJudul.text = item.judul
        holder.tvDetail.text = item.detail
        holder.tvTanggal.text = item.tanggal

        holder.itemView.setOnClickListener {
            onItemClick?.invoke(item)
        }
    }

    override fun getItemCount(): Int = listLaporan.size
}
package com.example.dev_bengbeng

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class RiwayatLaporanActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_riwayat_laporan)

        val btnBack = findViewById<TextView>(R.id.btnBack)
        btnBack?.setOnClickListener {
            finish()
        }

        // Penerapan RecyclerView dan CustomAdapter dengan data dinamis dari LaporanStorage
        val rvRiwayatLaporan = findViewById<RecyclerView>(R.id.rvRiwayatLaporan)
        rvRiwayatLaporan.layoutManager = LinearLayoutManager(this)
        rvRiwayatLaporan.adapter = LaporanAdapter(LaporanStorage.daftarLaporan)
    }
}
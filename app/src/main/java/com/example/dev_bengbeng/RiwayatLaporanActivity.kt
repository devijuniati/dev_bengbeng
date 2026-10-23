package com.example.dev_bengbeng

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class RiwayatLaporanActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_riwayat_laporan)

        val btnBack = findViewById<TextView>(R.id.btnBack)
        btnBack?.setOnClickListener {
            finish()
        }
    }
}
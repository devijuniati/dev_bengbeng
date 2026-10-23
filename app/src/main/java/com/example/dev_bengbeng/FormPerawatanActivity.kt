package com.example.dev_bengbeng

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class FormPerawatanActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_form_perawatan)

        val btnSimpan = findViewById<Button>(R.id.btnSimpan)
        btnSimpan?.setOnClickListener {
            // Notifikasi pesan berhasil
            Toast.makeText(this, "Data laporan berhasil disimpan!", Toast.LENGTH_SHORT).show()

            // Pindah ke halaman Riwayat Laporan Kebun
            val intent = Intent(this, RiwayatLaporanActivity::class.java)
            startActivity(intent)

            // Menutup form agar tidak bisa balik ke form kosong saat tekan back
            finish()
        }
    }
}
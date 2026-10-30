package com.example.dev_bengbeng

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class FormPerawatanActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_form_perawatan)

        val etHasilPanen = findViewById<EditText>(R.id.etHasilPanen)
        val btnSimpan = findViewById<Button>(R.id.btnSimpan)

        btnSimpan.setOnClickListener {
            val inputPanenStr = etHasilPanen.text.toString()
            val nilaiPanen = inputPanenStr.toFloatOrNull() ?: 0f

            // Notifikasi sukses
            Toast.makeText(this, "Data Laporan Berhasil Disimpan", Toast.LENGTH_SHORT).show()

            // Pindah ke Grafik Panen dengan membawa nilai panen
            val intent = Intent(this, GrafikPanenActivity::class.java)
            intent.putExtra("DATA_PANEN", nilaiPanen)
            startActivity(intent)

            finish()
        }
    }
}
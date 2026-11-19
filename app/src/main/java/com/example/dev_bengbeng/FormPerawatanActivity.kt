package com.example.dev_bengbeng

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.util.Calendar
import java.util.Locale

object LaporanStorage {
    val daftarLaporan = mutableListOf(
        LaporanModel("Pemupukan NPK Granul", "Dosis: 500 Kg", "24 Okt 2026"),
        LaporanModel("Penyemprotan Hama Daun", "Area Blok B", "15 Okt 2026"),
        LaporanModel("Pemangkasan Pelepah", "Total: 120 Pokok", "10 Okt 2026")
    )

    // Awalnya kosong, terisi otomatis saat input panen di Form Perawatan
    val daftarPanen = mutableListOf<Float>()
}

class FormPerawatanActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_form_perawatan)

        val btnBackForm = findViewById<TextView>(R.id.btnBackForm)
        val etTanggal = findViewById<EditText>(R.id.etTanggal)
        val etJenisPupuk = findViewById<EditText>(R.id.etJenisPupuk)
        val etDosis = findViewById<EditText>(R.id.etDosis)
        val etHasilPanen = findViewById<EditText>(R.id.etHasilPanen)
        val etCatatan = findViewById<EditText>(R.id.etCatatan)
        val btnSimpan = findViewById<Button>(R.id.btnSimpan)

        // Tombol kembali di header
        btnBackForm.setOnClickListener {
            finish()
        }

        // Memunculkan kalender DatePicker saat kolom tanggal diklik
        etTanggal.setOnClickListener {
            val calendar = Calendar.getInstance()
            val tahun = calendar.get(Calendar.YEAR)
            val bulan = calendar.get(Calendar.MONTH)
            val hari = calendar.get(Calendar.DAY_OF_MONTH)

            val datePicker = DatePickerDialog(
                this,
                { _, selectedYear, selectedMonth, selectedDay ->
                    val tanggalTerpilih = String.format(
                        Locale.getDefault(),
                        "%02d/%02d/%d",
                        selectedDay,
                        selectedMonth + 1,
                        selectedYear
                    )
                    etTanggal.setText(tanggalTerpilih)
                },
                tahun,
                bulan,
                hari
            )
            datePicker.show()
        }

        btnSimpan.setOnClickListener {
            val tanggalStr = etTanggal.text.toString().trim()
            if (tanggalStr.isEmpty()) {
                Toast.makeText(this, "Silakan pilih tanggal laporan terlebih dahulu", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val jenisStr = etJenisPupuk.text.toString().trim().ifEmpty { "Perawatan Kebun" }
            val dosisStr = etDosis.text.toString().trim()
            val inputPanenStr = etHasilPanen.text.toString().trim()
            val catatanStr = etCatatan.text.toString().trim()

            val detailList = mutableListOf<String>()
            if (dosisStr.isNotEmpty()) detailList.add("Dosis: $dosisStr Kg")
            if (inputPanenStr.isNotEmpty()) detailList.add("Panen: $inputPanenStr Ton")
            if (catatanStr.isNotEmpty()) detailList.add(catatanStr)
            val detailFinal = detailList.joinToString(" • ").ifEmpty { "Kegiatan tercatat" }

            // Masuk ke Riwayat Laporan
            LaporanStorage.daftarLaporan.add(0, LaporanModel(jenisStr, detailFinal, tanggalStr))

            // Jika kolom Hasil Panen (Ton) diisi > 0, masukkan ke data Grafik Panen
            val nilaiPanen = inputPanenStr.toFloatOrNull() ?: 0f
            if (nilaiPanen > 0f) {
                LaporanStorage.daftarPanen.add(nilaiPanen)
            }

            Toast.makeText(this, "Data Laporan Berhasil Disimpan", Toast.LENGTH_SHORT).show()

            val intent = Intent(this, GrafikPanenActivity::class.java)
            startActivity(intent)

            finish()
        }
    }
}
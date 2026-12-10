package com.example.dev_bengbeng

import android.os.Bundle
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import kotlinx.coroutines.launch

class RiwayatLaporanActivity : AppCompatActivity() {

    private lateinit var rvRiwayatLaporan: RecyclerView
    private val listData = mutableListOf<LaporanModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_riwayat_laporan)

        val btnBack = findViewById<TextView>(R.id.btnBack)
        btnBack?.setOnClickListener {
            finish()
        }

        rvRiwayatLaporan = findViewById(R.id.rvRiwayatLaporan)
        rvRiwayatLaporan.layoutManager = LinearLayoutManager(this)
        rvRiwayatLaporan.adapter = LaporanAdapter(listData) { item ->
            showActionDialog(item)
        }

        loadNotesFromSupabase()
    }

    private fun loadNotesFromSupabase() {
        lifecycleScope.launch {
            try {
                val response = SupabaseApiClient.service.getNotes()
                if (response.isSuccessful) {
                    val notes = response.body().orEmpty()
                    listData.clear()
                    for (note in notes) {
                        val parts = note.content.split(" | Tgl: ")
                        val detail = parts.getOrNull(0) ?: note.content
                        val tanggal = parts.getOrNull(1) ?: "Supabase DB"
                        listData.add(LaporanModel(note.title, detail, tanggal, note.id))
                    }
                    rvRiwayatLaporan.adapter?.notifyDataSetChanged()
                } else {
                    Toast.makeText(this@RiwayatLaporanActivity, "Gagal memuat data (${response.code()})", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Toast.makeText(this@RiwayatLaporanActivity, "Offline: menampilkan data lokal", Toast.LENGTH_SHORT).show()
                listData.clear()
                listData.addAll(LaporanStorage.daftarLaporan)
                rvRiwayatLaporan.adapter?.notifyDataSetChanged()
            }
        }
    }

    private fun showActionDialog(item: LaporanModel) {
        if (item.id == null) {
            Toast.makeText(this, "Data dummy lokal tidak bisa diedit di Supabase", Toast.LENGTH_SHORT).show()
            return
        }

        val options = arrayOf("Edit Laporan (Update)", "Hapus Laporan (Delete)")
        MaterialAlertDialogBuilder(this)
            .setTitle(item.judul)
            .setItems(options) { _, which ->
                when (which) {
                    0 -> showEditDialog(item)
                    1 -> deleteNoteFromSupabase(item.id)
                }
            }
            .show()
    }

    private fun showEditDialog(item: LaporanModel) {
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(50, 30, 50, 10)
        }

        val etTitle = EditText(this).apply {
            hint = "Judul Perawatan"
            setText(item.judul)
        }
        val etDetail = EditText(this).apply {
            hint = "Detail Perawatan"
            setText(item.detail)
        }

        layout.addView(etTitle)
        layout.addView(etDetail)

        MaterialAlertDialogBuilder(this)
            .setTitle("Edit Laporan Perawatan")
            .setView(layout)
            .setPositiveButton("Simpan Perubahan") { _, _ ->
                val newTitle = etTitle.text.toString().trim()
                val newDetail = etDetail.text.toString().trim()
                if (newTitle.isNotEmpty() && item.id != null) {
                    updateNoteInSupabase(item.id, newTitle, "$newDetail | Tgl: ${item.tanggal}")
                }
            }
            .setNegativeButton("Batal", null)
            .show()
    }

    private fun updateNoteInSupabase(id: Long, title: String, content: String) {
        lifecycleScope.launch {
            try {
                val response = SupabaseApiClient.service.updateNote(
                    idFilter = "eq.$id",
                    note = NoteModel(title = title, content = content)
                )
                if (response.isSuccessful) {
                    Toast.makeText(this@RiwayatLaporanActivity, "Laporan berhasil diperbarui!", Toast.LENGTH_SHORT).show()
                    loadNotesFromSupabase()
                } else {
                    Toast.makeText(this@RiwayatLaporanActivity, "Gagal update (${response.code()})", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Toast.makeText(this@RiwayatLaporanActivity, "Error: ${e.localizedMessage}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun deleteNoteFromSupabase(id: Long) {
        lifecycleScope.launch {
            try {
                val response = SupabaseApiClient.service.deleteNote(idFilter = "eq.$id")
                if (response.isSuccessful) {
                    Toast.makeText(this@RiwayatLaporanActivity, "Laporan berhasil dihapus!", Toast.LENGTH_SHORT).show()
                    loadNotesFromSupabase()
                } else {
                    Toast.makeText(this@RiwayatLaporanActivity, "Gagal hapus (${response.code()})", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Toast.makeText(this@RiwayatLaporanActivity, "Error: ${e.localizedMessage}", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
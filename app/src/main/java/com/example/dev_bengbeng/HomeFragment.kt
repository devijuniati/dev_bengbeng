package com.example.dev_bengbeng

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.fragment.app.Fragment

class HomeFragment : Fragment(R.layout.fragment_home) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnFormulir = view.findViewById<Button>(R.id.btnFormulir) // sesuaikan ID tombol di fragment_home.xml
        btnFormulir?.setOnClickListener {
            val intent = Intent(requireContext(), FormPerawatanActivity::class.java)
            startActivity(intent)
        }

        val btnRiwayat = view.findViewById<Button>(R.id.btnRiwayat) // sesuaikan ID tombol di fragment_home.xml
        btnRiwayat?.setOnClickListener {
            val intent = Intent(requireContext(), RiwayatLaporanActivity::class.java)
            startActivity(intent)
        }
        val btnKalender = view.findViewById<Button>(R.id.btnKalender)
        btnKalender.setOnClickListener {
            val intent = Intent(requireContext(), KalenderActivity::class.java)
            startActivity(intent)
        }
        val cardGrafikPanen = view.findViewById<androidx.cardview.widget.CardView>(R.id.cardGrafikPanen)
        cardGrafikPanen.setOnClickListener {
            val intent = Intent(requireContext(), GrafikPanenActivity::class.java)
            startActivity(intent)
        }
    }
}
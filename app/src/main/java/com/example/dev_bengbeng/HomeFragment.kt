package com.example.dev_bengbeng

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.cardview.widget.CardView
import androidx.fragment.app.Fragment

class HomeFragment : Fragment(R.layout.fragment_home) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnFormulir = view.findViewById<Button>(R.id.btnFormulir)
        btnFormulir?.setOnClickListener {
            val intent = Intent(requireContext(), FormPerawatanActivity::class.java)
            startActivity(intent)
        }

        val btnRiwayat = view.findViewById<Button>(R.id.btnRiwayat)
        btnRiwayat?.setOnClickListener {
            val intent = Intent(requireContext(), RiwayatLaporanActivity::class.java)
            startActivity(intent)
        }

        val btnKalender = view.findViewById<Button>(R.id.btnKalender)
        btnKalender?.setOnClickListener {
            val intent = Intent(requireContext(), KalenderActivity::class.java)
            startActivity(intent)
        }

        val btnWebEdukasi = view.findViewById<View>(R.id.btnWebEdukasi)
        btnWebEdukasi?.setOnClickListener {
            val intent = Intent(requireContext(), ForumKebunActivity::class.java)
            startActivity(intent)
        }

        val cardGrafikPanen = view.findViewById<CardView>(R.id.cardGrafikPanen)
        cardGrafikPanen?.setOnClickListener {
            val intent = Intent(requireContext(), GrafikPanenActivity::class.java)
            startActivity(intent)
        }

        val btnPertemuan13 = view.findViewById<Button>(R.id.btnPertemuan13)
        btnPertemuan13?.setOnClickListener {
            val intent = Intent(requireContext(), ThirteenthActivity::class.java)
            startActivity(intent)
        }
    }
}

















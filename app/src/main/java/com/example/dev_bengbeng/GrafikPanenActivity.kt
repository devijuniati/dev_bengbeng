package com.example.dev_bengbeng

import android.graphics.Color
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.github.mikephil.charting.charts.BarChart
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.data.BarEntry
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter
import java.util.Locale

class GrafikPanenActivity : AppCompatActivity() {

    private lateinit var tvAkumulasi: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_grafik_panen)

        val toolbar = findViewById<Toolbar>(R.id.toolbarGrafik)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { finish() }

        val barChart = findViewById<BarChart>(R.id.barChartPanen)
        tvAkumulasi = findViewById(R.id.tvAkumulasiPanen)

        // Ambil data panen yang diinput dari FormPerawatanActivity (awalnya kosong)
        val riwayatPanen = LaporanStorage.daftarPanen
        val p1 = riwayatPanen.getOrElse(0) { 0f }
        val p2 = riwayatPanen.getOrElse(1) { 0f }
        val p3 = riwayatPanen.getOrElse(2) { 0f }
        val p4 = riwayatPanen.getOrElse(3) { 0f }

        setupBarChart(barChart, p1, p2, p3, p4)

        val total = riwayatPanen.sum()
        if (total == 0f) {
            tvAkumulasi.text = "0.0 Ton (Belum ada data panen)"
        } else {
            val totalFormatted = String.format(Locale.getDefault(), "%.2f", total)
            tvAkumulasi.text = "$totalFormatted Ton (${riwayatPanen.size}x Panen Tercatat)"
        }
    }

    private fun setupBarChart(barChart: BarChart, p1: Float, p2: Float, p3: Float, p4: Float) {
        val entries = ArrayList<BarEntry>()
        entries.add(BarEntry(0f, p1))
        entries.add(BarEntry(1f, p2))
        entries.add(BarEntry(2f, p3))
        entries.add(BarEntry(3f, p4))

        val dataSet = BarDataSet(entries, "Hasil Panen")

        // Palet warna soft bertema alam/sawit
        dataSet.colors = listOf(
            Color.parseColor("#81C784"), // Soft Green
            Color.parseColor("#80CBC4"), // Soft Teal
            Color.parseColor("#FFE082"), // Soft Amber/Gold
            Color.parseColor("#A5D6A7")  // Pastel Leaf Green
        )
        dataSet.valueTextColor = Color.parseColor("#1B5E20")
        dataSet.valueTextSize = 11f

        val barData = BarData(dataSet)
        barData.barWidth = 0.45f

        barChart.data = barData
        barChart.description.isEnabled = false
        barChart.legend.isEnabled = false
        barChart.setNoDataText("Belum ada data panen yang diinput")
        barChart.animateY(800)

        val labels = arrayOf("Panen 1", "Panen 2", "Panen 3", "Panen 4")
        val xAxis = barChart.xAxis
        xAxis.valueFormatter = IndexAxisValueFormatter(labels)
        xAxis.position = XAxis.XAxisPosition.BOTTOM
        xAxis.granularity = 1f
        xAxis.isGranularityEnabled = true
        xAxis.setDrawGridLines(false)
        xAxis.textColor = Color.parseColor("#333333")
        xAxis.textSize = 11f

        barChart.axisRight.isEnabled = false
        val yAxis = barChart.axisLeft
        yAxis.textColor = Color.parseColor("#333333")
        yAxis.axisMinimum = 0f
        if (p1 == 0f && p2 == 0f && p3 == 0f && p4 == 0f) {
            yAxis.axisMaximum = 2.0f
        } else {
            yAxis.resetAxisMaximum()
        }

        barChart.invalidate()
    }
}
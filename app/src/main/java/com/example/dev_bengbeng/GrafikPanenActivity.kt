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
        tvAkumulasi = findViewById<TextView>(R.id.tvAkumulasiPanen)

        // Contoh Data Hasil Panen (Ton)
        val m1 = 0.8f
        val m2 = 1.2f
        val m3 = 1.0f
        val m4 = 1.5f

        setupBarChart(barChart, m1, m2, m3, m4)

        // Hitung total akumulasi
        val total = m1 + m2 + m3 + m4
        tvAkumulasi.text = "$total Ton (+12% Meningkat)"
    }

    private fun setupBarChart(barChart: BarChart, m1: Float, m2: Float, m3: Float, m4: Float) {
        val entries = ArrayList<BarEntry>()
        entries.add(BarEntry(0f, m1))
        entries.add(BarEntry(1f, m2))
        entries.add(BarEntry(2f, m3))
        entries.add(BarEntry(3f, m4))

        val dataSet = BarDataSet(entries, "Hasil Panen")

        // Gradasi warna hijau tema SawitMON
        dataSet.colors = listOf(
            Color.parseColor("#1565C0"),
            Color.parseColor("#1B5E20"),
            Color.parseColor("#FF9800"),
            Color.parseColor("#4CAF50")
        )
        dataSet.valueTextColor = Color.BLACK
        dataSet.valueTextSize = 12f

        val barData = BarData(dataSet)
        barData.barWidth = 0.45f

        barChart.data = barData
        barChart.description.isEnabled = false
        barChart.legend.isEnabled = false
        barChart.animateY(1000)

        val labels = arrayOf("Minggu 1", "Minggu 2", "Minggu 3", "Minggu 4")
        val xAxis = barChart.xAxis
        xAxis.valueFormatter = IndexAxisValueFormatter(labels)
        xAxis.position = XAxis.XAxisPosition.BOTTOM
        xAxis.setDrawGridLines(false)
        xAxis.textColor = Color.BLACK
        xAxis.textSize = 11f

        barChart.axisRight.isEnabled = false
        val yAxis = barChart.axisLeft
        yAxis.textColor = Color.BLACK
        yAxis.axisMinimum = 0f

        barChart.invalidate()
    }
}
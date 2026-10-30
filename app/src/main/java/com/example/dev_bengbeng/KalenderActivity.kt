package com.example.dev_bengbeng

import android.os.Bundle
import android.widget.CalendarView
import android.widget.TextView
import android.widget.TimePicker
import androidx.appcompat.app.AppCompatActivity
import java.util.Calendar

class KalenderActivity : AppCompatActivity() {

    private var selectedTanggal = ""
    private var selectedJam = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_kalender)

        val calendarView = findViewById<CalendarView>(R.id.calendarView)
        val timePicker = findViewById<TimePicker>(R.id.timePicker)
        val tvHasilPilihan = findViewById<TextView>(R.id.tvHasilPilihan)

        // Set nilai awal tanggal & jam
        val calendar = Calendar.getInstance()
        selectedTanggal = "${calendar.get(Calendar.DAY_OF_MONTH)}/${calendar.get(Calendar.MONTH) + 1}/${calendar.get(Calendar.YEAR)}"
        selectedJam = String.format("%02d:%02d WIB", timePicker.hour, timePicker.minute)

        updateText(tvHasilPilihan)

        // Listener perubahan tanggal
        calendarView.setOnDateChangeListener { _, year, month, dayOfMonth ->
            selectedTanggal = "$dayOfMonth/${month + 1}/$year"
            updateText(tvHasilPilihan)
        }

        // Listener perubahan jam
        timePicker.setOnTimeChangedListener { _, hourOfDay, minute ->
            selectedJam = String.format("%02d:%02d WIB", hourOfDay, minute)
            updateText(tvHasilPilihan)
        }
    }

    private fun updateText(textView: TextView) {
        // Teks hanya menampilkan tanggal dan jam di bagian atas
        textView.text = "$selectedTanggal | $selectedJam"
    }
}
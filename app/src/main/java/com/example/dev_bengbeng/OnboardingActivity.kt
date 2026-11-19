package com.example.dev_bengbeng

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2

data class OnboardItem(
    val icon: String,
    val judul: String,
    val deskripsi: String
)

class OnboardingActivity : AppCompatActivity() {

    private lateinit var viewPager: ViewPager2
    private lateinit var btnNext: Button
    private lateinit var tvIndikator: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_onboarding)

        viewPager = findViewById(R.id.viewPagerOnboarding)
        btnNext = findViewById(R.id.btnNextOnboard)
        tvIndikator = findViewById(R.id.tvIndikator)
        val tvLewati = findViewById<TextView>(R.id.tvLewati)

        val daftarSlide = listOf(
            OnboardItem(
                "🌴",
                "Selamat Datang di SawitMON",
                "Solusi digital untuk memantau aktivitas perawatan dan kondisi perkebunan kelapa sawit Anda."
            ),
            OnboardItem(
                "📊",
                "Pantau Harga TBS & Grafik Panen",
                "Dapatkan informasi harga TBS harian serta analisis grafik hasil panen kebun secara berkala."
            ),
            OnboardItem(
                "📅",
                "Jadwal & Riwayat Terstruktur",
                "Catat riwayat pemupukan, pengendalian hama, dan kalender kegiatan kebun dengan rapi."
            )
        )

        viewPager.adapter = OnboardAdapter(daftarSlide)

        viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                tvIndikator.text = "${position + 1} / ${daftarSlide.size}"
                btnNext.text = if (position == daftarSlide.size - 1) "Mulai Sekarang" else "Lanjut"
            }
        })

        btnNext.setOnClickListener {
            if (viewPager.currentItem < daftarSlide.size - 1) {
                viewPager.currentItem += 1
            } else {
                pindahKeLogin()
            }
        }

        tvLewati.setOnClickListener {
            pindahKeLogin()
        }
    }

    private fun pindahKeLogin() {
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }

    class OnboardAdapter(private val items: List<OnboardItem>) :
        RecyclerView.Adapter<OnboardAdapter.OnboardViewHolder>() {

        class OnboardViewHolder(view: View) : RecyclerView.ViewHolder(view) {
            val tvIcon: TextView = view.findViewById(R.id.tvIconOnboard)
            val tvJudul: TextView = view.findViewById(R.id.tvJudulOnboard)
            val tvDeskripsi: TextView = view.findViewById(R.id.tvDeskripsiOnboard)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OnboardViewHolder {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_onboarding, parent, false)
            return OnboardViewHolder(view)
        }

        override fun onBindViewHolder(holder: OnboardViewHolder, position: Int) {
            val item = items[position]
            holder.tvIcon.text = item.icon
            holder.tvJudul.text = item.judul
            holder.tvDeskripsi.text = item.deskripsi
        }

        override fun getItemCount(): Int = items.size
    }
}
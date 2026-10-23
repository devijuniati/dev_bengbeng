package com.example.dev_bengbeng

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toolbar = findViewById<Toolbar>(R.id.toolbarMain)
        setSupportActionBar(toolbar)

        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnMasuk = findViewById<Button>(R.id.btnMasuk)
        val btnProfile = findViewById<Button>(R.id.btnProfile)
        val btnRegisterWithGmail = findViewById<Button>(R.id.btnRegisterWithGmail)

        // Navigation ke halaman Register with Gmail
        btnRegisterWithGmail?.setOnClickListener {
            val intent = Intent(this, GmailInputActivity::class.java)
            startActivity(intent)
        }

        btnMasuk?.setOnClickListener {
            val username = etUsername.text.toString().trim()
            val password = etPassword.text.toString().trim()

            // Ambil data user yang tersimpan di SharedPreferences (dari halaman Register)
            val sharedPref = getSharedPreferences("UserData", Context.MODE_PRIVATE)
            val savedUser = sharedPref.getString("USERNAME", "")
            val savedPass = sharedPref.getString("PASSWORD", "")

            // Kondisi 1: username == password
            val isSameUserPass = username.isNotEmpty() && username == password

            // Kondisi 2: username dan password sesuai data SharedPreferences
            val isMatchPref = username.isNotEmpty() && username == savedUser && password == savedPass

            if (isSameUserPass || isMatchPref) {
                // Simpan status session login
                val sessionPref = getSharedPreferences("SawitMonPref", Context.MODE_PRIVATE)
                val editor = sessionPref.edit()
                editor.putBoolean("isLogin", true)
                editor.apply()

                // Login Berhasil -> Arahkan ke HomeActivity
                val intent = Intent(this, HomeActivity::class.java)
                startActivity(intent)
                finish()
            } else {
                // Login Gagal -> Tampilkan pesan error menggunakan MaterialAlertDialog
                MaterialAlertDialogBuilder(this)
                    .setTitle("Login Gagal")
                    .setMessage("Username atau Password salah! (Pastikan username sama dengan password, atau sudah terdaftar via SharedPreferences)")
                    .setPositiveButton("Coba Lagi", null)
                    .show()
            }
        }

        btnProfile?.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent)
        }
    }
}
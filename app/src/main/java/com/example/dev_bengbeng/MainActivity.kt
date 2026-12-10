package com.example.dev_bengbeng

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.lifecycle.lifecycleScope
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import kotlinx.coroutines.launch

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

        // Navigasi ke halaman Register with Gmail
        btnRegisterWithGmail?.setOnClickListener {
            val intent = Intent(this, GmailInputActivity::class.java)
            startActivity(intent)
        }

        btnMasuk?.setOnClickListener {
            val username = etUsername.text.toString().trim()
            val password = etPassword.text.toString().trim()

            if (username.isEmpty() || password.isEmpty()) {
                MaterialAlertDialogBuilder(this)
                    .setTitle("Login Gagal")
                    .setMessage("Username dan Password tidak boleh kosong!")
                    .setPositiveButton("OK", null)
                    .show()
                return@setOnClickListener
            }

            // Cek kondisi cadangan lokal (username == password atau SharedPreferences)
            val sharedPref = getSharedPreferences("UserData", Context.MODE_PRIVATE)
            val savedUser = sharedPref.getString("USERNAME", "")
            val savedPass = sharedPref.getString("PASSWORD", "")
            val isLocalMatch = (username == password) || (username == savedUser && password == savedPass)

            btnMasuk.isEnabled = false
            btnMasuk.text = "Memeriksa..."

            lifecycleScope.launch {
                try {
                    // Cek akun langsung ke tabel users di Supabase
                    val response = SupabaseApiClient.service.loginByUsername(
                        usernameFilter = "eq.$username",
                        passwordFilter = "eq.$password"
                    )

                    val userList = response.body()
                    val isSupabaseMatch = response.isSuccessful && !userList.isNullOrEmpty()

                    if (isSupabaseMatch || isLocalMatch) {
                        // Simpan data user dari Supabase ke SharedPreferences agar Profil tetap terbaca
                        if (isSupabaseMatch) {
                            val user = userList!![0]
                            sharedPref.edit().apply {
                                putString("USERNAME", user.username)
                                putString("EMAIL", user.email)
                                putString("PASSWORD", user.password)
                                apply()
                            }
                        }

                        // Simpan status session login
                        val sessionPref = getSharedPreferences("SawitMonPref", Context.MODE_PRIVATE)
                        sessionPref.edit().putBoolean("isLogin", true).apply()

                        // Login Berhasil -> Arahkan ke HomeActivity
                        val intent = Intent(this@MainActivity, HomeActivity::class.java)
                        startActivity(intent)
                        finish()
                    } else {
                        MaterialAlertDialogBuilder(this@MainActivity)
                            .setTitle("Login Gagal")
                            .setMessage("Username atau Password salah! Pastikan akun sudah terdaftar di Supabase.")
                            .setPositiveButton("Coba Lagi", null)
                            .show()
                    }
                } catch (e: Exception) {
                    // Jika offline tapi cocok dengan data lokal, tetap izinkan masuk
                    if (isLocalMatch) {
                        val sessionPref = getSharedPreferences("SawitMonPref", Context.MODE_PRIVATE)
                        sessionPref.edit().putBoolean("isLogin", true).apply()
                        startActivity(Intent(this@MainActivity, HomeActivity::class.java))
                        finish()
                    } else {
                        MaterialAlertDialogBuilder(this@MainActivity)
                            .setTitle("Koneksi Gagal")
                            .setMessage("Gagal terhubung ke Supabase: ${e.localizedMessage}")
                            .setPositiveButton("OK", null)
                            .show()
                    }
                } finally {
                    btnMasuk.isEnabled = true
                    btnMasuk.text = "Masuk"
                }
            }
        }

        btnProfile?.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent)
        }
    }
}
package com.example.dev_bengbeng

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import kotlinx.coroutines.launch

class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val etNama = findViewById<EditText>(R.id.etNama)
        val etEmail = findViewById<EditText>(R.id.etEmailReg)
        val etUsername = findViewById<EditText>(R.id.etUsernameReg)
        val etPassword = findViewById<EditText>(R.id.etPasswordReg)
        val btnRegister = findViewById<Button>(R.id.btnSubmitRegister)

        val emailFromIntent = intent.getStringExtra("EXTRA_EMAIL")
        if (!emailFromIntent.isNullOrEmpty()) {
            etEmail.setText(emailFromIntent)
        }

        btnRegister?.setOnClickListener {
            val nama = etNama.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val username = etUsername.text.toString().trim()
            val password = etPassword.text.toString().trim()

            if (nama.isEmpty() || email.isEmpty() || username.isEmpty() || password.isEmpty()) {
                showDialog("Gagal Registrasi", "Semua field wajib diisi!")
            } else if (username.contains(" ")) {
                showDialog("Gagal Registrasi", "Username tidak boleh mengandung spasi!")
            } else if (password.length < 6) {
                showDialog("Gagal Registrasi", "Password minimal 6 karakter!")
            } else {
                btnRegister.isEnabled = false
                btnRegister.text = "Menyimpan..."

                val newUser = UserModel(
                    username = username,
                    email = email,
                    password = password
                )

                lifecycleScope.launch {
                    try {
                        val response = SupabaseApiClient.service.registerUser(newUser)

                        if (response.isSuccessful) {
                            // Tetap simpan ke SharedPreferences lokal
                            val sharedPref = getSharedPreferences("UserData", Context.MODE_PRIVATE)
                            sharedPref.edit().apply {
                                putString("NAMA", nama)
                                putString("EMAIL", email)
                                putString("USERNAME", username)
                                putString("PASSWORD", password)
                                apply()
                            }

                            MaterialAlertDialogBuilder(this@RegisterActivity)
                                .setTitle("Registrasi Berhasil")
                                .setMessage("Akun berhasil didaftarkan ke database Supabase!")
                                .setPositiveButton("OK") { _, _ ->
                                    val intent = Intent(this@RegisterActivity, MainActivity::class.java)
                                    intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
                                    startActivity(intent)
                                    finish()
                                }
                                .setCancelable(false)
                                .show()
                        } else {
                            val errorMsg = response.errorBody()?.string() ?: "Email sudah terdaftar atau terjadi kesalahan server."
                            showDialog("Gagal Registrasi", "Kode ${response.code()}: $errorMsg")
                        }
                    } catch (e: Exception) {
                        showDialog("Koneksi Gagal", "Pastikan internet aktif: ${e.localizedMessage}")
                    } finally {
                        btnRegister.isEnabled = true
                        btnRegister.text = "Daftar"
                    }
                }
            }
        }
    }

    private fun showDialog(title: String, message: String) {
        MaterialAlertDialogBuilder(this)
            .setTitle(title)
            .setMessage(message)
            .setPositiveButton("OK", null)
            .show()
    }
}
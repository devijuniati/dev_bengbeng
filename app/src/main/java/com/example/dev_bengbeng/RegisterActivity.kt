package com.example.dev_bengbeng

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.dialog.MaterialAlertDialogBuilder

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
        etEmail.setText(emailFromIntent)

        btnRegister?.setOnClickListener {
            val nama = etNama.text.toString().trim()
            val username = etUsername.text.toString().trim()
            val password = etPassword.text.toString().trim()

            if (nama.isEmpty() || username.isEmpty() || password.isEmpty()) {
                showDialog("Gagal Registrasi", "Semua field wajib diisi!")
            } else if (username.contains(" ")) {
                showDialog("Gagal Registrasi", "Username tidak boleh mengandung spasi!")
            } else if (password.length < 6) {
                showDialog("Gagal Registrasi", "Password minimal 6 karakter!")
            } else {
                // Simpan data ke SharedPreferences
                val sharedPref = getSharedPreferences("UserData", Context.MODE_PRIVATE)
                val editor = sharedPref.edit()
                editor.putString("NAMA", nama)
                editor.putString("EMAIL", emailFromIntent)
                editor.putString("USERNAME", username)
                editor.putString("PASSWORD", password)
                editor.apply()

                // Tampilkan Dialog dan Pindah Langsung ke MainActivity saat OK diklik
                MaterialAlertDialogBuilder(this)
                    .setTitle("Registrasi Berhasil")
                    .setMessage("Data registrasi berhasil disimpan!")
                    .setPositiveButton("OK") { _, _ ->
                        val intent = Intent(this, MainActivity::class.java)
                        // Hapus tumpukan halaman GmailInput & Register agar langsung ke Login
                        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
                        startActivity(intent)
                        finish()
                    }
                    .setCancelable(false)
                    .show()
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
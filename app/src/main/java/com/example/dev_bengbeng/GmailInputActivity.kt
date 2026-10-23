package com.example.dev_bengbeng

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class GmailInputActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_gmail_input)

        val etGmail = findViewById<EditText>(R.id.etGmail)
        val btnLanjut = findViewById<Button>(R.id.btnLanjut)

        btnLanjut?.setOnClickListener {
            val email = etGmail.text.toString().trim()

            if (email.isEmpty()) {
                showErrorDialog("Email tidak boleh kosong!")
            } else if (!email.endsWith("@gmail.com")) {
                showErrorDialog("Email harus menggunakan domain @gmail.com")
            } else {
                val intent = Intent(this@GmailInputActivity, RegisterActivity::class.java)
                intent.putExtra("EXTRA_EMAIL", email)
                startActivity(intent)
            }
        }
    }

    private fun showErrorDialog(message: String) {
        MaterialAlertDialogBuilder(this)
            .setTitle("Peringatan")
            .setMessage(message)
            .setPositiveButton("OK", null)
            .show()
    }
}
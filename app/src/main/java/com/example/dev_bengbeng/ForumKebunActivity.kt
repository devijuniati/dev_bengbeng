package com.example.dev_bengbeng

import android.app.AlertDialog
import android.content.Context
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class ForumKebunActivity : AppCompatActivity() {

    private lateinit var listContainer: LinearLayout
    private lateinit var etMessage: EditText
    private lateinit var btnSend: Button
    private var currentUsername: String = "Petani Sawit"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val prefs = getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)
        currentUsername = prefs.getString("username", null)
            ?: prefs.getString("email", "Petani Sawit")?.substringBefore("@")
                    ?: "Petani Sawit"

        // Root layout utama
        val rootLayout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.parseColor("#F1F5F2"))
        }

        // 1. HEADER ATAS (Dengan padding otomatis untuk Status Bar)
        val headerLayout = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            setBackgroundColor(Color.parseColor("#1B5E20"))
            gravity = Gravity.CENTER_VERTICAL
            elevation = 8f
        }

        val btnBack = TextView(this).apply {
            text = "←"
            setTextColor(Color.WHITE)
            textSize = 22f
            setTypeface(null, Typeface.BOLD)
            setPadding(40, 28, 32, 28)
            setOnClickListener { finish() }
        }

        val titleContainer = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(0, 24, 32, 24)
        }

        val tvTitle = TextView(this).apply {
            text = "Forum Diskusi Kebun"
            setTextColor(Color.WHITE)
            textSize = 18f
            setTypeface(null, Typeface.BOLD)
        }

        val tvSubtitle = TextView(this).apply {
            text = "Terhubung ke Supabase • Login: $currentUsername"
            setTextColor(Color.parseColor("#C8E6C9"))
            textSize = 12f
        }

        titleContainer.addView(tvTitle)
        titleContainer.addView(tvSubtitle)
        headerLayout.addView(btnBack)
        headerLayout.addView(titleContainer)
        rootLayout.addView(headerLayout)

        // 2. AREA DAFTAR PESAN (Scrollable)
        val scrollView = ScrollView(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
            clipToPadding = false
        }

        listContainer = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 28, 32, 28)
        }
        scrollView.addView(listContainer)
        rootLayout.addView(scrollView)

        // 3. AREA INPUT PESAN DI BAWAH (Dengan padding otomatis untuk Navigation Bar & Keyboard)
        val bottomWrapper = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.WHITE)
            elevation = 16f
        }

        val divider = View(this).apply {
            layoutParams = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 2)
            setBackgroundColor(Color.parseColor("#E0E0E0"))
        }
        bottomWrapper.addView(divider)

        val inputBar = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(24, 20, 24, 20)
        }

        val inputBg = GradientDrawable().apply {
            setColor(Color.parseColor("#F5F7F5"))
            cornerRadius = 24f
            setStroke(2, Color.parseColor("#C8E6C9"))
        }

        etMessage = EditText(this).apply {
            hint = "Tulis catatan atau diskusi kebun..."
            setHintTextColor(Color.parseColor("#757575"))
            setTextColor(Color.parseColor("#1B1B1B"))
            textSize = 14f
            background = inputBg
            setPadding(32, 24, 32, 24)
            maxLines = 3
            layoutParams = LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f).apply {
                marginEnd = 16
            }
        }

        val btnBg = GradientDrawable().apply {
            setColor(Color.parseColor("#2E7D32"))
            cornerRadius = 24f
        }

        btnSend = Button(this).apply {
            text = "Kirim"
            isAllCaps = false
            setTextColor(Color.WHITE)
            textSize = 14f
            setTypeface(null, Typeface.BOLD)
            background = btnBg
            setPadding(36, 22, 36, 22)
            minimumHeight = 0
            minHeight = 0
        }

        inputBar.addView(etMessage)
        inputBar.addView(btnSend)
        bottomWrapper.addView(inputBar)
        rootLayout.addView(bottomWrapper)

        setContentView(rootLayout)

        // Atur jarak aman otomatis untuk status bar atas, navigation bar bawah, dan keyboard (IME)
        ViewCompat.setOnApplyWindowInsetsListener(rootLayout) { _, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            val imeInsets = insets.getInsets(WindowInsetsCompat.Type.ime())
            val bottomPadding = maxOf(systemBars.bottom, imeInsets.bottom)

            headerLayout.setPadding(0, systemBars.top, 0, 0)
            bottomWrapper.setPadding(0, 0, 0, bottomPadding)
            insets
        }

        btnSend.setOnClickListener {
            val text = etMessage.text.toString().trim()
            if (text.isEmpty()) {
                Toast.makeText(this, "Pesan tidak boleh kosong", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            sendMessage(text)
        }

        loadMessages()
    }

    private fun loadMessages() {
        lifecycleScope.launch {
            try {
                val response = SupabaseApiClient.service.getMessages()
                if (response.isSuccessful) {
                    val messages = response.body() ?: emptyList()
                    renderMessages(messages)
                } else {
                    Toast.makeText(
                        this@ForumKebunActivity,
                        "Gagal memuat pesan (${response.code()})",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            } catch (e: Exception) {
                Toast.makeText(
                    this@ForumKebunActivity,
                    "Error koneksi: ${e.localizedMessage}",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    private fun renderMessages(messages: List<MessageModel>) {
        listContainer.removeAllViews()

        if (messages.isEmpty()) {
            val emptyTv = TextView(this).apply {
                text = "Belum ada pesan diskusi.\nKetik pesan di bawah untuk memulai."
                setTextColor(Color.parseColor("#757575"))
                textSize = 14f
                gravity = Gravity.CENTER
                setPadding(32, 120, 32, 32)
            }
            listContainer.addView(emptyTv)
            return
        }

        for (msg in messages) {
            val cardBg = GradientDrawable().apply {
                setColor(Color.WHITE)
                cornerRadius = 24f
                setStroke(2, Color.parseColor("#E0E6E1"))
            }

            val card = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                background = cardBg
                elevation = 4f
                setPadding(32, 24, 32, 24)
                layoutParams = LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
                ).apply {
                    bottomMargin = 20
                }
            }

            val topRow = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER_VERTICAL
            }

            val tvSender = TextView(this).apply {
                text = msg.sender
                setTextColor(Color.parseColor("#1B5E20"))
                textSize = 13f
                setTypeface(null, Typeface.BOLD)
                layoutParams = LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f)
            }

            val tvBadge = TextView(this).apply {
                text = "Edit / Hapus ✎"
                setTextColor(Color.parseColor("#689F38"))
                textSize = 11f
            }

            topRow.addView(tvSender)
            topRow.addView(tvBadge)

            val tvBody = TextView(this).apply {
                text = msg.messageText
                setTextColor(Color.parseColor("#212121"))
                textSize = 15f
                setPadding(0, 12, 0, 0)
            }

            card.addView(topRow)
            card.addView(tvBody)

            card.setOnClickListener {
                showActionDialog(msg)
            }

            listContainer.addView(card)
        }
    }

    private fun sendMessage(text: String) {
        btnSend.isEnabled = false
        lifecycleScope.launch {
            try {
                val request = MessageModel(sender = currentUsername, messageText = text)
                val response = SupabaseApiClient.service.createMessage(request)
                if (response.isSuccessful) {
                    etMessage.setText("")
                    Toast.makeText(this@ForumKebunActivity, "Pesan terkirim!", Toast.LENGTH_SHORT).show()
                    loadMessages()
                } else {
                    Toast.makeText(
                        this@ForumKebunActivity,
                        "Gagal mengirim (${response.code()})",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            } catch (e: Exception) {
                Toast.makeText(
                    this@ForumKebunActivity,
                    "Error: ${e.localizedMessage}",
                    Toast.LENGTH_SHORT
                ).show()
            } finally {
                btnSend.isEnabled = true
            }
        }
    }

    private fun showActionDialog(msg: MessageModel) {
        val options = arrayOf("Edit Pesan (Update)", "Hapus Pesan (Delete)")
        AlertDialog.Builder(this)
            .setTitle("Pesan dari ${msg.sender}")
            .setItems(options) { _, which ->
                when (which) {
                    0 -> showEditDialog(msg)
                    1 -> confirmDelete(msg)
                }
            }
            .show()
    }

    private fun showEditDialog(msg: MessageModel) {
        val container = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 24, 48, 8)
        }
        val input = EditText(this).apply {
            setText(msg.messageText)
            setSelection(text.length)
        }
        container.addView(input)

        AlertDialog.Builder(this)
            .setTitle("Edit Pesan")
            .setView(container)
            .setPositiveButton("Simpan") { _, _ ->
                val newText = input.text.toString().trim()
                val msgId = msg.id
                if (newText.isNotEmpty() && msgId != null) {
                    updateMessage(msgId, msg.sender, newText)
                }
            }
            .setNegativeButton("Batal", null)
            .show()
    }

    private fun updateMessage(id: Long, sender: String, newText: String) {
        lifecycleScope.launch {
            try {
                val response = SupabaseApiClient.service.updateMessage(
                    idFilter = "eq.$id",
                    message = MessageModel(sender = sender, messageText = newText)
                )
                if (response.isSuccessful) {
                    Toast.makeText(this@ForumKebunActivity, "Pesan diperbarui!", Toast.LENGTH_SHORT).show()
                    loadMessages()
                } else {
                    Toast.makeText(this@ForumKebunActivity, "Gagal update (${response.code()})", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Toast.makeText(this@ForumKebunActivity, "Error: ${e.localizedMessage}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun confirmDelete(msg: MessageModel) {
        AlertDialog.Builder(this)
            .setTitle("Hapus Pesan")
            .setMessage("Yakin ingin menghapus pesan ini dari database?")
            .setPositiveButton("Hapus") { _, _ ->
                val msgId = msg.id
                if (msgId != null) {
                    deleteMessage(msgId)
                }
            }
            .setNegativeButton("Batal", null)
            .show()
    }

    private fun deleteMessage(id: Long) {
        lifecycleScope.launch {
            try {
                val response = SupabaseApiClient.service.deleteMessage(idFilter = "eq.$id")
                if (response.isSuccessful) {
                    Toast.makeText(this@ForumKebunActivity, "Pesan dihapus!", Toast.LENGTH_SHORT).show()
                    loadMessages()
                } else {
                    Toast.makeText(this@ForumKebunActivity, "Gagal hapus (${response.code()})", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Toast.makeText(this@ForumKebunActivity, "Error: ${e.localizedMessage}", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
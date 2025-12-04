package com.kayla.apppertama

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Profile : AppCompatActivity() {

    private lateinit var tvNama: TextView
    private lateinit var tvPendidikan: TextView
    private lateinit var tvEmail: TextView
    private lateinit var tvInstagram: TextView
    private lateinit var btnLogout: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        // Initialize views
        tvNama = findViewById(R.id.tv_nama)
        tvPendidikan = findViewById(R.id.tv_pendidikan)
        tvEmail = findViewById(R.id.tv_email)
        tvInstagram = findViewById(R.id.tv_instagram)
        btnLogout = findViewById(R.id.btn_logout)

        // Set data

        // Logout button click listener
        btnLogout.setOnClickListener {
            // Kembali ke MainActivity (beranda)
            val intent = Intent(this, cardview::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish() // Menutup activity profile
        }
    }
}
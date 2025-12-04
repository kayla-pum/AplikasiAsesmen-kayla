package com.kayla.apppertama// Ganti dengan package Anda

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class konversisuhu : AppCompatActivity() {

    // Deklarasi variabel
    private lateinit var etAngka: EditText
    private lateinit var spInput: Spinner
    private lateinit var spOut: Spinner
    private lateinit var btnConvert: Button
    private lateinit var tvHasil: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_konversisuhu)

        // Inisialisasi komponen
        etAngka = findViewById(R.id.etangka)
        spInput = findViewById(R.id.spinput)
        spOut = findViewById(R.id.spout)
        btnConvert = findViewById(R.id.btnconvert)
        tvHasil = findViewById(R.id.tvHasil)

        // Setup spinner adapters
        setupSpinners()

        // Setup button click listener
        btnConvert.setOnClickListener {
            konversiSuhu()
        }
    }

    private fun setupSpinners() {
        // Array satuan suhu
        val satuanSuhu = arrayOf("Celcius", "Fahrenheit", "Kelvin", "Reamur")

        // Adapter untuk spinner input
        val adapterInput = ArrayAdapter(this, android.R.layout.simple_spinner_item, satuanSuhu)
        adapterInput.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spInput.adapter = adapterInput

        // Adapter untuk spinner output
        val adapterOut = ArrayAdapter(this, android.R.layout.simple_spinner_item, satuanSuhu)
        adapterOut.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spOut.adapter = adapterOut

        // Set default selection
        spInput.setSelection(0) // Celcius
        spOut.setSelection(1) // Fahrenheit
    }

    private fun konversiSuhu() {
        // Validasi input
        val inputText = etAngka.text.toString().trim()

        if (inputText.isEmpty()) {
            Toast.makeText(this, "Masukkan angka terlebih dahulu!", Toast.LENGTH_SHORT).show()
            etAngka.requestFocus()
            return
        }

        try {
            // Ambil nilai input
            val nilaiInput = inputText.toDouble()
            val satuanAwal = spInput.selectedItem.toString()
            val satuanTujuan = spOut.selectedItem.toString()

            // Lakukan konversi
            val hasil = hitungKonversi(nilaiInput, satuanAwal, satuanTujuan)

            // Tampilkan hasil
            tvHasil.text = String.format("Hasil: %.2f °%s = %.2f °%s",
                nilaiInput, satuanAwal.first(), hasil, satuanTujuan.first())

        } catch (e: NumberFormatException) {
            Toast.makeText(this, "Masukkan angka yang valid!", Toast.LENGTH_SHORT).show()
            etAngka.requestFocus()
        }
    }

    private fun hitungKonversi(nilai: Double, dari: String, ke: String): Double {
        // Konversi ke Celcius terlebih dahulu
        val nilaiDalamCelcius = when (dari) {
            "Celcius" -> nilai
            "Fahrenheit" -> (nilai - 32) * 5/9
            "Kelvin" -> nilai - 273.15
            "Reamur" -> nilai * 5/4
            else -> nilai
        }

        // Konversi dari Celcius ke satuan tujuan
        return when (ke) {
            "Celcius" -> nilaiDalamCelcius
            "Fahrenheit" -> (nilaiDalamCelcius * 9/5) + 32
            "Kelvin" -> nilaiDalamCelcius + 273.15
            "Reamur" -> nilaiDalamCelcius * 4/5
            else -> nilaiDalamCelcius
        }
    }
}
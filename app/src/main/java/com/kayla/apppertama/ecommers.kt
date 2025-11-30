package com.kayla.apppertama

import android.media.Image
import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ecommers : AppCompatActivity() {
    lateinit var sabun1 : LinearLayout
    lateinit var sabun2 :LinearLayout
    lateinit var sabun3 :LinearLayout
    lateinit var sabun4 :LinearLayout
    lateinit var sabun5 :LinearLayout
    lateinit var sabun6 :LinearLayout
    lateinit var sabun7 :LinearLayout
    lateinit var total:TextView
    private var totalItem = 0
    private var totalHarga = 0

    data class Produk(val nama: String, val harga:Int,var jumlah:Int=0)
    private val daftarProduk = listOf(
        Produk("LUNARÉ", 75000),
        Produk("VELVETA", 60000),
        Produk("SERENITY", 85000),
        Produk("BOTANICA", 90000),
        Produk("Lümen", 50000),
        Produk("Celessta", 55000)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_ecommers)
        //lunare`
        val plus1 =findViewById<ImageView>(R.id.plus)
        val minus1 =findViewById<ImageView>(R.id.minus)
        val angka1 =findViewById<TextView>(R.id.angka)
        val plus2 = findViewById<ImageView>(R.id.plus2)
        val minus2 = findViewById<ImageView>(R.id.minus2)
        val angka2 = findViewById<TextView>(R.id.angka2)
        val total = findViewById<TextView>(R.id.total)
        val totalItem = daftarProduk.sumOf { it.jumlah }
        val TotalHarga = daftarProduk.sumOf { it.jumlah * it.harga }
        total.text = "Total Pesanan: $totalItem barang - Rp. $totalHarga"
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
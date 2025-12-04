package com.kayla.apppertama

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class cardview : AppCompatActivity() {
    //membuat insiasi variable
    //lateinit var cardView: CardView
    lateinit var iklimcuaca: LinearLayout
    lateinit var kalender: CardView
    lateinit var pegawai: CardView
    lateinit var galeri: CardView
    lateinit var penjualan: CardView
    lateinit var keluar: CardView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.farmer_sense)
        init()
        //menambahkan kode onclick pada card view
//        cardView.setOnClickListener {
//            Toast.makeText(this@cardview, "CardView Home Diklik", Toast.LENGTH_SHORT).show()
//        }
        iklimcuaca.setOnClickListener {
            val keBaru = Intent(this, MainActivity::class.java)
            startActivity(keBaru)
            Toast.makeText(this@cardview, "CardView Home Diklik", Toast.LENGTH_SHORT).show()
        }
        kalender.setOnClickListener {
            val keBaru = Intent(this, ecommers::class.java)
            startActivity(keBaru)
            Toast.makeText(this@cardview, "CardView Home Diklik", Toast.LENGTH_SHORT).show()
        }
        pegawai.setOnClickListener {
            val keBaru = Intent(this,konversisuhu::class.java)
            startActivity(keBaru)
            Toast.makeText(this@cardview, "CardView Home Diklik", Toast.LENGTH_SHORT).show()

        }
        galeri.setOnClickListener {
            val keBaru = Intent(this,kalkulator::class.java)
            startActivity(keBaru)
            Toast.makeText(this@cardview, "CardView Home Diklik", Toast.LENGTH_SHORT).show()
        }
        penjualan.setOnClickListener {
            val keBaru = Intent(this, Profile::class.java)
            startActivity(keBaru)
            Toast.makeText(this@cardview, "CardView Home Diklik", Toast.LENGTH_SHORT).show()
        }
        keluar.setOnClickListener {
            val builder = AlertDialog.Builder(this)
            builder.setTitle("Keluar Aplikasi")
            builder.setMessage("Apakah Anda yakin ingin keluar dari aplikasi ?")

            builder.setPositiveButton("Ya") { dialog, which ->
                finishAffinity()
            }

            builder.setNegativeButton("Tidak") { dialog, which ->
                dialog.dismiss()
            }

            val dialog = builder.create()
            dialog.show()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
    //fungsi fungsi baru
    fun init(){
        //mengisi variable
        //cardView = findViewById(R.id.main)
        iklimcuaca = findViewById(R.id.iklimcuaca)
        kalender = findViewById(R.id.Kalender)
        pegawai = findViewById(R.id.pegawai)
        galeri = findViewById(R.id.galeri)
        penjualan = findViewById(R.id.penjualan)
        keluar = findViewById(R.id.keluar)
    }
}
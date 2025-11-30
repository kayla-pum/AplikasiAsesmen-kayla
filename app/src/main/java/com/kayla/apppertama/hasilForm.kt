package com.kayla.apppertama

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


class hasilForm : AppCompatActivity() {
    //membuat lateinit
    lateinit var nama:TextView
    lateinit var alamat:TextView
    lateinit var nohp:TextView
    lateinit var agama:TextView
    lateinit var jenisKelamin:TextView
    lateinit var hobi:TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_hasil_form)
        init()
        val etnama = intent.getStringExtra("nama")
        val etalamat = intent.getStringExtra("alamat")
        val etnohp = intent.getStringExtra("nohp")
        val etagama = intent.getStringExtra("agama")
        val etjenisKelamin = intent.getStringExtra("jeniskelamin")
        val ethobi = intent.getStringExtra("hobi")

        nama.text = "Nama: $etnama"
        alamat.text = "Alamat: $etalamat"
        nohp.text = "No HP: $etnohp"
        agama.text = "Agama: $etagama"
        jenisKelamin.text = "Jenis Kelamin: $etjenisKelamin"
        hobi.text = "Hobi: $ethobi,"
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
    //membuat function
    fun init(){
        nama=findViewById(R.id.frNama)
        alamat=findViewById(R.id.frRumah)
        nohp=findViewById(R.id.frHp)
        agama=findViewById(R.id.frAgama)
        jenisKelamin=findViewById(R.id.frJeniskelamin)
        hobi=findViewById(R.id.frHobi)
    }
}
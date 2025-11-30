package com.kayla.apppertama

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    // 1. Buat variabel
    lateinit var nama: EditText
    lateinit var alamat: EditText
    lateinit var nohp: EditText
    lateinit var simpan: Button
    lateinit var agama: Spinner
    lateinit var jeniskelamin: RadioGroup
    lateinit var baca: CheckBox
    lateinit var nulis: CheckBox
    lateinit var renang: CheckBox
    lateinit var bertapa: CheckBox

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        init()

        // 3. Aksi tombol simpan
        simpan.setOnClickListener {
            val namaText = nama.text.toString()
            val alamatText = alamat.text.toString()
            val nohpText = nohp.text.toString()
            val agama = agama.selectedItem.toString()
            //jenis kelamin
            val selectedId = jeniskelamin.checkedRadioButtonId
            val selectedRadio = findViewById<RadioButton>(selectedId)
            val gender = selectedRadio.text.toString()
            //hobi
            val  hobiList = mutableListOf<String>()
            if (baca.isChecked) hobiList.add("Membaca")
            if (nulis.isChecked) hobiList.add("Menulis")
            if (renang.isChecked) hobiList.add("Berenang")
            if (bertapa.isChecked) hobiList.add("Bertapa")
            val hobi = hobiList.joinToString(", ")





            val keHasil = Intent(this, hasilForm::class.java)
            keHasil.putExtra("nama", namaText)
            keHasil.putExtra("alamat", alamatText)
            keHasil.putExtra("nohp", nohpText)
            keHasil.putExtra("agama", agama)
            keHasil.putExtra("jeniskelamin", gender)
            keHasil.putExtra("hobi", hobi)
            startActivity(keHasil)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    // 4. Inisialisasi view
    fun init() {
        nama = findViewById(R.id.etnama)
        alamat = findViewById(R.id.etalamat)
        nohp = findViewById(R.id.etNoHP)
        simpan = findViewById(R.id.simpan)
        agama = findViewById(R.id.agama)
        jeniskelamin = findViewById(R.id.rggender)
        baca = findViewById(R.id.baca)
        nulis = findViewById(R.id.nulis)
        renang = findViewById(R.id.renang)
        bertapa = findViewById(R.id.tapa)
        agama = findViewById(R.id.agama)
        //fun spinner
        }

    }

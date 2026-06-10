package com.example.praktikum_2

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class tugas1 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_tugas1)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val inputNim = findViewById<EditText>(R.id.et_nim)
        val inputNama = findViewById<EditText>(R.id.et_nama)
        val inputProdi = findViewById<EditText>(R.id.et_prodi)
        val tombolProses = findViewById<Button>(R.id.bt_proses)
        tombolProses.setOnClickListener {
            val nim = inputNim.text.toString()
            val nama = inputNama.text.toString()
            val prodi = inputProdi.text.toString()
            val kalimatPerkenalan = "Halo, perkenalkan saya $nama dengan NIM $nim pada Program Studi $prodi"
            Toast.makeText(applicationContext, kalimatPerkenalan, Toast.LENGTH_LONG).show()
        }
    }
}
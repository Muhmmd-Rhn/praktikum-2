package com.example.praktikum_2

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class Latihan2Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_latihan2)

        val bt_proses = findViewById<Button>(R.id.bt_proses)
        val et_nama = findViewById<EditText>(R.id.et_nama)
        val et_hasil = findViewById<EditText>(R.id.et_hasil)

        bt_proses.setOnClickListener {
            et_hasil.text = et_nama.text
        }
    }
}
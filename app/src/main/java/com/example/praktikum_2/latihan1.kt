package com.example.praktikum_2

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView

class Latihan1 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_latihan1)

        val textView1 = findViewById<TextView>(R.id.textView1)
        textView1.text="Hello World"
    }
}
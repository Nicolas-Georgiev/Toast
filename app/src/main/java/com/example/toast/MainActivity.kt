package com.example.toast

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var count = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toastButton: Button = findViewById(R.id.button_toast)
        val countButton: Button = findViewById(R.id.button_count)
        val countText: TextView = findViewById(R.id.text_count)

        toastButton.setOnClickListener {
            Toast.makeText(this, "¡Hola desde Toast!", Toast.LENGTH_SHORT).show()
        }

        countButton.setOnClickListener {
            count++
            countText.text = count.toString()
        }
    }
}


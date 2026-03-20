package com.example.lab10_multi_thread

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val tvCounter = findViewById<TextView>(R.id.tvCounter)
        val btnStart = findViewById<Button>(R.id.btnStart)

        btnStart.setOnClickListener {
            btnStart.isEnabled = false // Vô hiệu hóa nút khi đang đếm
            Thread {
                for (i in 1..10) {
                    try {
                        Thread.sleep(1000)
                    } catch (e: InterruptedException) {
                        e.printStackTrace()
                    }
                    
                    runOnUiThread {
                        tvCounter.text = i.toString()
                    }
                }
                
                runOnUiThread {
                    Toast.makeText(this, "Đã đếm xong!", Toast.LENGTH_SHORT).show()
                    btnStart.isEnabled = true // Kích hoạt lại nút
                }
            }.start()
        }
    }
}
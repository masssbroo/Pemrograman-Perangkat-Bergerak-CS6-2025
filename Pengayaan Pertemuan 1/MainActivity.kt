package com.hardy.helloandroid

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Mencari Button berdasarkan ID yang ada di XML
        val btnAbout = findViewById<Button>(R.id.btnAbout)

        // Implementasi fungsi klik untuk memunculkan Toast (Soal 17)
        btnAbout.setOnClickListener {
            Toast.makeText(this, "Android dikembangkan oleh Google sejak 2005!", Toast.LENGTH_SHORT).show()
        }

        Log.d("MainActivity", "onCreate() dipanggil")
    }

    // Soal 18 & 19: Callback Lifecycle dan Log
    override fun onStart() {
        super.onStart()
        Log.d("MainActivity", "onStart() dipanggil")
    }

    override fun onResume() {
        super.onResume()
        Log.d("MainActivity", "onResume() dipanggil")
    }

    override fun onPause() {
        super.onPause()
        Log.d("MainActivity", "onPause() dipanggil")
    }

    override fun onStop() {
        super.onStop()
        Log.d("MainActivity", "onStop() dipanggil")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("MainActivity", "onDestroy() dipanggil")
    }
}
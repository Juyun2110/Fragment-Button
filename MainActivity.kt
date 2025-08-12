package com.example.fragmentintroduction

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val btnRed = findViewById<Button>(R.id.buttonRed)
        val btnBlue = findViewById<Button>(R.id.buttonBlue)

        btnRed.setOnClickListener {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, RedFragment())
                .addToBackStack(null)
                .commit()
        }

        btnBlue.setOnClickListener{
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, BlueFragment())
                .addToBackStack(null)
                .commit()
        }


    }
}
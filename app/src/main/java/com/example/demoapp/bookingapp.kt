package com.example.demoapp

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class bookingapp : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_bookingapp)

        val bookTicketButton: Button = findViewById(R.id.id5)
        bookTicketButton.setOnClickListener {
            Toast.makeText(this, "Book Ticket button clicked", Toast.LENGTH_SHORT).show()
        }

        val watchTrailerButton: Button = findViewById(R.id.watch_trailer_button)
        watchTrailerButton.setOnClickListener {
            Toast.makeText(this, "Watch Trailer button clicked", Toast.LENGTH_SHORT).show()
        }
    }
}
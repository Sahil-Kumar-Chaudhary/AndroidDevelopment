package com.example.demoapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.bottomappbar.BottomAppBar

class eligibilitycriteria : AppCompatActivity() {
    lateinit var a: EditText
    lateinit var b: EditText
    lateinit var c: Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_eligibilitycriteria)

        a = findViewById(R.id.Cgpa)
        b = findViewById(R.id.year)
        c = findViewById(R.id.button6)

        c.setOnClickListener {
            val x = a.text.toString().toFloat()
            val y = b.text.toString().toFloat()


        }


    }
}
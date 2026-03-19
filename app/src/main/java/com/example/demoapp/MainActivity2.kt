package com.example.demoapp

import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity2 : AppCompatActivity() {
    lateinit var a: Button
    lateinit var b: Button
    lateinit var c: EditText
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)
        a = findViewById(R.id.et3)
        b = findViewById(R.id.et4)
        c=findViewById(R.id.et1)
        a.setOnClickListener {
            var s=c.text.toString()
            Toast.makeText(this,s+"Login Successfully",Toast.LENGTH_SHORT).show()
        }
        b.setOnClickListener {
            Toast.makeText(this,"Find Your Account",Toast.LENGTH_SHORT).show()
        }

    }
}
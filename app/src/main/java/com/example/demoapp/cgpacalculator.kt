package com.example.demoapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class cgpacalculator : AppCompatActivity() {
    lateinit var a: EditText
    lateinit var b: EditText
    lateinit var c: Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_cgpacalculator)

        a=findViewById(R.id.t1)
        b=findViewById(R.id.t2)
        c=findViewById(R.id.button5)
        c.setOnClickListener {
            var x=a.text.toString().toFloat()
            var y=b.text.toString().toFloat()
            var z=(x+y)/2
            Toast.makeText(this,"Your CGPA is: "+z,Toast.LENGTH_SHORT).show()
        }



    }
}
package com.example.fuelmate.view.view.activities

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.fuelmate.R
import com.google.android.material.floatingactionbutton.FloatingActionButton

class Page_2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_page2)
        val back = findViewById<FloatingActionButton>(R.id.backBtn)
        val next = findViewById<FloatingActionButton>(R.id.NextBtn)
        val skip = findViewById<TextView>(R.id.skip)
        skip.setOnClickListener {
            val intent = Intent(this@Page_2, Login::class.java)
            startActivity(intent)
            finish()
        }
        next.setOnClickListener {
            val intent = Intent(this@Page_2, Page_3::class.java)
            startActivity(intent)
            finish()
        }
        back.setOnClickListener {
            val intent = Intent(this@Page_2, GetStarted_1::class.java)
            startActivity(intent)
            finish()
        }
    }
}
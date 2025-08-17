package com.example.fuelmate.view.view.activities

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.fuelmate.R
import com.google.android.material.floatingactionbutton.FloatingActionButton

class Page_3 : AppCompatActivity() {
    lateinit var back: FloatingActionButton
    lateinit var next: FloatingActionButton
    lateinit var skip: TextView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_page3)
        back = findViewById(R.id.backBtn)
        next = findViewById(R.id.NextBtn)
        skip = findViewById(R.id.skip)
        back.setOnClickListener(View.OnClickListener {
            val intent = Intent(this@Page_3, Page_2::class.java)
            startActivity(intent)
            finish()
        })
        skip.setOnClickListener(View.OnClickListener {
            val intent = Intent(this@Page_3, Login::class.java)
            startActivity(intent)
            finish()
        })
        next.setOnClickListener(View.OnClickListener {
            val intent = Intent(this@Page_3, Page_4::class.java)
            startActivity(intent)
            finish()
        })
    }
}
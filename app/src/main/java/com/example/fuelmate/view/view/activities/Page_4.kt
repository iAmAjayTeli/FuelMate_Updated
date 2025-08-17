package com.example.fuelmate.view.view.activities

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.fuelmate.R
import com.google.android.material.floatingactionbutton.FloatingActionButton

class Page_4 : AppCompatActivity() {
    lateinit var skip: TextView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_page4)
        val back = findViewById<FloatingActionButton>(R.id.backBtn)
        val finish = findViewById<Button>(R.id.finish)
        skip = findViewById(R.id.skip)
        finish.setOnClickListener {
            val intent = Intent(this@Page_4, Login::class.java)
            startActivity(intent)
            finish()
        }
        skip.setOnClickListener(View.OnClickListener {
            val intent = Intent(this@Page_4, Login::class.java)
            startActivity(intent)
            finish()
        })
        back.setOnClickListener {
            val intent = Intent(this@Page_4, Page_3::class.java)
            startActivity(intent)
            finish()
        }
    }
}
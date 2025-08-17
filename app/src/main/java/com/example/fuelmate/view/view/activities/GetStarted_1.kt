package com.example.fuelmate.view.view.activities

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.fuelmate.R
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.firebase.auth.FirebaseAuth

class GetStarted_1 : AppCompatActivity() {
    var mAuth: FirebaseAuth? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_getstarted_1)
        val btn = findViewById<FloatingActionButton>(R.id.NextBtn)
        val skip = findViewById<TextView>(R.id.skip)
        skip.setOnClickListener {
            val intent = Intent(this@GetStarted_1, Login::class.java)
            startActivity(intent)
            finish()
        }
        mAuth = FirebaseAuth.getInstance()
        btn.setOnClickListener {
            val intent = Intent(this@GetStarted_1, Page_2::class.java)
            startActivity(intent)
            finish()
        }
        if (mAuth!!.currentUser != null) {
            val intent = Intent(this@GetStarted_1, MainActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}
package com.example.fuelmate.view.view.activities

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import com.example.fuelmate.R

class SplashScreen : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash_screen)
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        val thread = Thread {
            try {
                Thread.sleep(1000)
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                val intent = Intent(this@SplashScreen, GetStarted_1::class.java)
                startActivity(intent)
                finish()
            }
        }
        thread.start()
    }
}
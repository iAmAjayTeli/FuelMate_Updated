package com.example.fuelmate.view.view.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import com.example.fuelmate.R
import com.example.fuelmate.databinding.ActivityForgotPasswordBinding
import com.google.android.gms.tasks.Task
import com.google.firebase.auth.FirebaseAuth
import java.util.Objects

class ForgotPassword : AppCompatActivity() {
   lateinit var binding:ActivityForgotPasswordBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this, R.layout.activity_forgot_password)
        binding.back.setOnClickListener {
            val intent = Intent(this@ForgotPassword, MainLogin::class.java)
            startActivity(intent)
            finish()
        }
        binding.reset.setOnClickListener {
            // Get the user's email address from an EditText or your input field
            val email = Objects.requireNonNull(binding.email.getText()).toString()
            FirebaseAuth.getInstance().sendPasswordResetEmail(email)
                .addOnCompleteListener { task: Task<Void?> ->
                    if (task.isSuccessful) {
                        // Password reset email sent successfully
                        Toast.makeText(
                            this@ForgotPassword,
                            "Password reset email sent. Check your inbox.",
                            Toast.LENGTH_SHORT
                        ).show()
                        val intent = Intent(this@ForgotPassword, reset_Email_sent::class.java)
                        startActivity(intent)
                    } else {
                        // If there is no user with that email, Firebase will return an error
                        Toast.makeText(
                            this@ForgotPassword,
                            "No user found with this email address.",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
        }
    }
}

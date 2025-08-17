package com.example.fuelmate.view.view.activities

import android.app.ProgressDialog
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.WindowManager
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import com.example.fuelmate.R
import com.example.fuelmate.databinding.ActivityMainLoginBinding
import com.google.firebase.auth.FirebaseAuth
import java.util.Objects

class MainLogin : AppCompatActivity() {
    lateinit var binding: ActivityMainLoginBinding
    lateinit var mAuth: FirebaseAuth
    lateinit var dialog: ProgressDialog
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this, R.layout.activity_main_login)
        mAuth = FirebaseAuth.getInstance()
        dialog = ProgressDialog(this@MainLogin)
        dialog!!.setTitle("Login")
        dialog!!.setMessage("Login to your Account")
        binding.Login.setOnClickListener {
            dialog!!.show()
            mAuth!!.signInWithEmailAndPassword(
                binding.email.getText().toString(),
                binding.password.getText().toString()
            )
                .addOnCompleteListener { task ->
                    dialog!!.dismiss()
                    if (task.isSuccessful) {
                        val user = mAuth.currentUser
                        val intent = Intent(this@MainLogin, MainActivity::class.java)
                        startActivity(intent)
                        finish()
                    } else {
                        Toast.makeText(
                            this@MainLogin,
                            Objects.requireNonNull(task.exception)?.message,
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
        }
        if (mAuth!!.currentUser != null) {
            val intent = Intent(this@MainLogin, MainActivity::class.java)
            startActivity(intent)
            finish()
        }
        if (Build.VERSION.SDK_INT >= 21) {
            val window = this.window
            window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS)
            window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS)
            window.statusBarColor = getResources().getColor(R.color.grey)
        }
        binding.newUser.setOnClickListener {
            val intent = Intent(this@MainLogin, Signup::class.java)
            startActivity(intent)
            finish()
        }
        binding.back.setOnClickListener {
            val intent = Intent(this@MainLogin, Login::class.java)
            startActivity(intent)
            finish()
        }
        binding.forgotPass.setOnClickListener {
            val intent = Intent(this@MainLogin, ForgotPassword::class.java)
            startActivity(intent)
            finish()
        }
    }
}

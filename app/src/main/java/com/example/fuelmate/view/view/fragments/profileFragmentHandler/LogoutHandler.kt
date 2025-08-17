package com.example.fuelmate.view.view.fragments.profileFragmentHandler

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.widget.AppCompatButton
import com.example.fuelmate.R
import com.example.fuelmate.view.view.activities.MainLogin
import com.google.firebase.auth.FirebaseAuth

class LogoutHandler(var context: Context) {
    fun logoutBtnClick(view: View?) {
        val builder = AlertDialog.Builder(
            context
        )
        val dialogView = LayoutInflater.from(context).inflate(R.layout.logout_confirm, null)
        builder.setView(dialogView)
        val dialog = builder.create()
        val btnLogout = dialogView.findViewById<AppCompatButton>(R.id.btn_logout)
        val btnCancel = dialogView.findViewById<AppCompatButton>(R.id.btn_cancel)
        btnLogout.setOnClickListener { // Handle logout here (e.g., sign out the user)
            // You can call a method to perform the logout action
            // and finish the activity if needed.

            // For example, if using Firebase Authentication:
            FirebaseAuth.getInstance().signOut()
            val intent = Intent(context, MainLogin::class.java)
            context.startActivity(intent)


            // Close the dialog
            dialog.dismiss()
        }
        btnCancel.setOnClickListener { // Cancel the dialog
            dialog.dismiss()
        }
        dialog.show()
    }
}

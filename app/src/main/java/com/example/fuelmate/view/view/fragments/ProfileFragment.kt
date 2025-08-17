package com.example.fuelmate.view.view.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.fuelmate.databinding.FragmentProfileBinding
import com.example.fuelmate.view.view.fragments.profileFragmentHandler.LogoutHandler
import com.example.fuelmate.view.view.fragments.profileFragmentHandler.ProfileItemClickHandler
import com.example.fuelmate.models.Users
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.*

class ProfileFragment : Fragment() {
    lateinit var binding: FragmentProfileBinding
    lateinit var profileItemClickHandler: ProfileItemClickHandler
    lateinit var firebaseAuth: FirebaseAuth
    lateinit var logoutHandler: LogoutHandler
    lateinit var users: Users

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val mAuth = FirebaseAuth.getInstance()
        val currentUser = mAuth.currentUser
        binding = FragmentProfileBinding.inflate(inflater, container, false)

        logoutHandler = LogoutHandler(inflater.context)
        profileItemClickHandler = ProfileItemClickHandler(
            inflater.context,
            binding,
            parentFragmentManager,
            logoutHandler
        )

        binding.setItemHandler(profileItemClickHandler)
        if (currentUser != null) {
            val userId = currentUser.uid
            val userRef = FirebaseDatabase.getInstance().getReference().child("Users").child(userId)
            userRef.addListenerForSingleValueEvent(object : ValueEventListener {
                override fun onDataChange(dataSnapshot: DataSnapshot) {
                    val user = dataSnapshot.getValue(Users::class.java)
                    if (user != null) {
                        binding.setUsers(user)
                        Toast.makeText(context, "" + user.username, Toast.LENGTH_SHORT)
                            .show() // Set the user object to the users variable
                    }
                }

                override fun onCancelled(databaseError: DatabaseError) {
                    // Handle errors
                }
            })
        }
        
        return binding.root
    }
}

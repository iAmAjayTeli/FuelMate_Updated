package com.example.fuelmate.view.view.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import com.example.fuelmate.R
import com.example.fuelmate.databinding.FragmentProfileUpdateBinding

class Profile_update : Fragment() {
    lateinit var  binding: FragmentProfileUpdateBinding
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_profile_update, container, false)

        binding.back.setOnClickListener{

                parentFragmentManager.popBackStack()
        }

        return binding.root
    }
}
package com.example.fuelmate.view.view.fragments

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.View.OnClickListener
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import com.example.fuelmate.R
import com.example.fuelmate.view.view.activities.order_fuel
import com.example.fuelmate.databinding.FragmentHomeBinding

class HomeFragment : Fragment(), OnClickListener {
    lateinit var binding: FragmentHomeBinding
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_home, container, false)


        binding.headerOrderNowBtn.setOnClickListener(this)
        binding.petrolLinear.setOnClickListener(this)
        binding.dieselLinear.setOnClickListener(this)
        binding.gasLinear.setOnClickListener(this)

        return binding.root
    }

    override fun onClick(v: View?) {
        val btnId = v?.id

        when (btnId) {
            R.id.petrolLinear -> {
                startIntent("Petrol")
            }
            R.id.dieselLinear -> {
                startIntent("Diesel")
            }
            R.id.headerOrderNowBtn -> {
                startIntent("OrderNow")
            }
            else -> {
                startIntent("Gas")
            }
        }
    }

    private fun startIntent(btnName: String) {
        val intent = Intent(activity, order_fuel::class.java)
        intent.putExtra("Buttom_Name", btnName)
        startActivity(intent)
    }
}
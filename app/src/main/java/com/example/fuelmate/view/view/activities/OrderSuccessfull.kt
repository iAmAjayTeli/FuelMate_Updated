package com.example.fuelmate.view.view.activities

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import com.example.fuelmate.R
import com.example.fuelmate.databinding.ActivityOrderSuccessfullBinding
import com.example.fuelmate.models.BillingAddressHelper
import com.example.fuelmate.models.Cart
import com.example.fuelmate.models.Order
import com.example.fuelmate.view.view.fragments.OrdersFragment

class OrderSuccessfull : AppCompatActivity() {
    private lateinit var billingAddress:BillingAddressHelper
    private lateinit var orderDetails: Cart
    lateinit var binding:ActivityOrderSuccessfullBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding=DataBindingUtil.setContentView(this, R.layout.activity_order_successfull)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        binding.clickableTxt.setOnClickListener {
           val selectedFragment:String= "OrderFragment"
            val intent=Intent(this@OrderSuccessfull, MainActivity::class.java)
            intent.putExtra("Fragment", selectedFragment)
            startActivity(intent)
            finish()

        }


    }


}
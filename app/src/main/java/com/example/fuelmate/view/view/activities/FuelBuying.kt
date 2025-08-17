package com.example.fuelmate.view.view.activities

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import com.example.fuelmate.R
import com.example.fuelmate.Repository.OrderRepository
import com.example.fuelmate.database.order.OrderDatabase
import com.example.fuelmate.databinding.ActivityFuelBuyingBinding
import com.example.fuelmate.models.BillingAddressHelper
import com.example.fuelmate.models.Cart
import com.example.fuelmate.models.Order
import com.example.fuelmate.util.Constants
import com.example.fuelmate.util.DeliveryCharges
import com.example.fuelmate.view.view.viewModel.order.OrderViewModel
import com.example.fuelmate.view.view.viewModel.order.OrderViewModelFactory
import com.google.android.material.snackbar.Snackbar
import com.razorpay.Checkout
import com.razorpay.PaymentData
import com.razorpay.PaymentResultWithDataListener
import org.json.JSONObject
import kotlin.properties.Delegates

class FuelBuying : AppCompatActivity(), PaymentResultWithDataListener {
    lateinit var binding:ActivityFuelBuyingBinding
    private lateinit var orderTable: Cart
    private lateinit var billingAddressHelper: BillingAddressHelper
    private var   totalPrice by Delegates.notNull<Double>()
    private lateinit var quantityType:String

    //Order
    lateinit var orderViewModel: OrderViewModel
    lateinit var orderRepository: OrderRepository
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding=DataBindingUtil.setContentView(this, R.layout.activity_fuel_buying)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.continueBtn.setOnClickListener {
            savePayment(totalPrice)
        }

        Checkout.preload(this@FuelBuying)

        binding.back.setOnClickListener{
           val backIntent= Intent(this@FuelBuying, MainActivity::class.java)
           startActivity(backIntent)
            finish()
        }
        //setting the state and cities spinner
        val state= resources.getStringArray(R.array.state)
        val cities= resources.getStringArray(R.array.cities)

        binding.stateSpinner.adapter=ArrayAdapter(this, android.R.layout.simple_spinner_item, state)
        binding.citiesSpinner.adapter= ArrayAdapter(this, android.R.layout.simple_spinner_item, cities)

        var selectedState= ""
        binding.stateSpinner.onItemSelectedListener=object :AdapterView.OnItemSelectedListener{
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {

                if(position>0){
                    Toast.makeText(this@FuelBuying, "selected  item: ${state[position]}", Toast.LENGTH_SHORT).show()
                    selectedState= state[position]
                }

            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
                TODO("Not yet implemented")
            }

        }

        var selectedCity= ""
        binding.citiesSpinner.onItemSelectedListener=object :AdapterView.OnItemSelectedListener{
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                if(position>0){
                    Toast.makeText(this@FuelBuying, "selected  item: ${cities[position]}", Toast.LENGTH_SHORT).show()
                    selectedCity= cities[position]
                }
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
                TODO("Not yet implemented")
            }

        }


         orderTable = intent.getParcelableExtra("orderDetails")!!
        Log.e("OrderDetails", "$orderTable")
        updateTheUI(orderTable)





        binding.orderDetailsBtn.setOnClickListener{
            try {
                binding.apply {
                    if (firstName.text!!.isNotEmpty()
                        && lastName.text!!.isNotEmpty()
                        && emailAddress.text!!.isNotEmpty()
                        && phoneNumber.text!!.isNotEmpty()
                        && emailAddress.text!!.isNotEmpty()
                        && selectedState.isNotEmpty()
                        && selectedCity.isNotEmpty()
                        &&pinCode.text!!.isNotEmpty()
                    )
                    {
                       updateTheOrderDetailsCardView(selectedCity)
                        passTheBillingAddress(selectedState, selectedCity)
                    }
                    else{
                        Toast.makeText(this@FuelBuying, "All field are required", Toast.LENGTH_SHORT).show()
                    }
                }
            }
            catch (e:Exception){
                Toast.makeText(this@FuelBuying, "${e.message}", Toast.LENGTH_SHORT).show()
            }
        }


    }

    private fun passTheBillingAddress(selectedState: String, selectedCity: String) {
        binding.apply {
            val firstName= firstName.text.toString()
            val lastName= lastName.text.toString()
            val emailAddress= emailAddress.text.toString()
            val phoneNumber= phoneNumber.text.toString()
            val state= selectedState
            val city= selectedCity
            val pinCode= pinCode.text.toString()

             billingAddressHelper= BillingAddressHelper(firstName, lastName, emailAddress, phoneNumber, state, city, pinCode, totalPrice.toString())
            Log.e("BillingAddress", "$billingAddressHelper")
        }
    }


    private fun updateTheOrderDetailsCardView(selectedCity: String) {
        binding.apply {
            orderDetailsBtnCardview.visibility=View.GONE
            orderDetailsTextview.visibility=View.VISIBLE
            orderDetailsCardView.visibility=View.VISIBLE
            continueBtnCardview.visibility=View.VISIBLE

            stateSpinner.isEnabled=false
            citiesSpinner.isEnabled=false
            pinCode.isEnabled=false

            val charges= DeliveryCharges.getDeliveryCharge(selectedCity)
            deliveryCharges.text= charges.toString()
             totalPrice= orderTable.fuelPrice?.let { charges.plus(it.toDouble()) }!!
            totalAmt.text= totalPrice.toString()

            }
        }





    private fun updateTheUI(orderTable: Cart) {
       binding.orderDetails= orderTable

        when(orderTable.fuelName){
            "Petrol" -> {

                updateTheTextView("litres")

            }

            "Diesel" ->{
                updateTheTextView("litres")
            }
            "Gas" -> {
               updateTheTextView("Gallons")
            }
        }
    }

    private fun updateTheTextView(text: String) {
        quantityType= text
        binding.apply {
            quantityText.text= text
            quantityType.text= text
        }
    }


    //payment code
    private fun savePayment(amount:Double){
        val checkout= Checkout()
        checkout.setKeyID(Constants.RAZORPAY_API)

        try{
            val options= JSONObject()
            options.put("name", "FuelMate Payment Page")
            options.put("description", "Please pay the total amount for the fuel delivery")
            options.put("image", R.drawable.petrol)
            options.put("theme.color", R.color.blue)
            options.put("currency", "INR")
            options.put("amount", amount*100)

            val retryObj= JSONObject()
            retryObj.put("enabled", true)
            retryObj.put("max_count", 4)
            retryObj.put("retry", retryObj)

            checkout.open(this@FuelBuying, options)
        }
        catch (e:Exception){
            Toast.makeText(this@FuelBuying, "Error in Payment", Toast.LENGTH_SHORT).show()
            e.printStackTrace()
        }

    }

    override fun onPaymentSuccess(p0: String?, p1: PaymentData?) {
        binding.apply {

            initializeForOrder(p1!!)

        }

    }

    private fun initializeForOrder(data:PaymentData) {
           orderRepository= OrderRepository(OrderDatabase(this))
           val factory= OrderViewModelFactory(orderRepository)
         orderViewModel= ViewModelProvider(this,factory).get(OrderViewModel::class.java)

        val order= Order(
           paymentData = data,
            orderFuelName = orderTable.fuelName!!,
            orderFuelImage = orderTable.fuelImage,
            orderFuelPrice = orderTable.fuelPrice!!,
            orderFuelQuantity = orderTable.fuelQuantity!!,
            orderFuelQuantityType = quantityType
        )

        orderViewModel.addToOrderFragment(order)

        val payment_id= data.paymentId
        Log.e("PaymentData", payment_id)
        val intent= Intent(this@FuelBuying, OrderSuccessfull::class.java)
        startActivity(intent)
        finish()

    }

    override fun onPaymentError(p0: Int, p1: String?, p2: PaymentData?) {
        binding.apply {
            Toast.makeText(this@FuelBuying, p1, Toast.LENGTH_SHORT).show()
        }
    }
}


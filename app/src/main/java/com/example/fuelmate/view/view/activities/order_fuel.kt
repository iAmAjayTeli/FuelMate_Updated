package com.example.fuelmate.view.view.activities

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.location.Geocoder
import android.location.Location
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.databinding.DataBindingUtil
import com.example.fuelmate.R
import com.example.fuelmate.databinding.ActivityOrderFuelBinding
import com.example.fuelmate.view.view.fragments.fragment_bottom_sheet
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.google.android.gms.maps.model.LatLng
import kotlinx.coroutines.DelicateCoroutinesApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.IOException
import java.util.Locale

class order_fuel : AppCompatActivity() {
    lateinit var orderFuelBinding: ActivityOrderFuelBinding
    lateinit var bottomSheetView: View
    lateinit var clickedBtn: String
    //location
    lateinit var fusedLocationProviderClient: FusedLocationProviderClient
    private lateinit var geocoder: Geocoder
    private lateinit var currentLatLng: LatLng
    @OptIn(DelicateCoroutinesApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        orderFuelBinding = DataBindingUtil.setContentView(this, R.layout.activity_order_fuel)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        geocoder = Geocoder(this, Locale.getDefault())
        fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(this)

        orderFuelBinding.currentLocationFinder.setOnClickListener{
           GlobalScope.launch(Dispatchers.Main) {
               getCurrentLocation()
           }
        }

        // Inflate the layout of the BottomSheetDialogFragment
        bottomSheetView = LayoutInflater.from(this).inflate(R.layout.fragment_bottom_sheet, null)







        orderFuelBinding.back.setOnClickListener {
            val intent = Intent(this@order_fuel, MainActivity::class.java)
            startActivity(intent)
            finish()

        }

        clickedBtn = intent.getStringExtra("Buttom_Name").toString()
        changeTheUi(clickedBtn)


        orderFuelBinding.submit.setOnClickListener {
            try {
                if (orderFuelBinding.personName.text!!.isNotEmpty()
                    && orderFuelBinding.userAddress.text!!.isNotEmpty()
                    && orderFuelBinding.fuelQuantity.text!!.isNotEmpty()
                ) {
                    val nameOfPerson = orderFuelBinding.personName.text.toString()
                    val addressOfPerson = orderFuelBinding.userAddress.text.toString()
                    val quantity = orderFuelBinding.fuelQuantity.text.toString()

                    val bottomSheetFragment = fragment_bottom_sheet.newInstance(
                        clickedBtn,
                        quantity,
                        nameOfPerson,
                        addressOfPerson
                    )
                    bottomSheetFragment.show(supportFragmentManager, bottomSheetFragment.tag)
                } else {
                    Toast.makeText(this, "All fields are required", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Toast.makeText(this, "${e.message}", Toast.LENGTH_SHORT).show()
            }


        }


    }

    private fun changeTheUi(btnName: String) {
        if (btnName != "OrderNow") {
            if (btnName == "Gas") {
                orderFuelBinding.apply {
                    fuelQuantityLayout.hint = "Enter Quantity(in Gallon)"
                    changeVisibility(btnName)
                }
            } else {
                changeVisibility(btnName)
            }
        } else {
            orderFuelBinding.apply {
                petrolBtn.setOnClickListener {
                    clickedBtn = "Petrol"
                    changeVisibility(clickedBtn)
                }

                disel.setOnClickListener {
                    clickedBtn = "Diesel"
                    changeVisibility(clickedBtn)
                }
                gas.setOnClickListener {
                    clickedBtn = "Gas"
                    changeVisibility(clickedBtn)
                }
            }
        }


    }

    private fun changeVisibility(btnName: String) {
        orderFuelBinding.apply {
            typeOfFuel.text = "You have selected"
            petrolBtn.text = btnName
            petrolBtn.isClickable = false
            diselCardView.visibility = View.GONE
            gasCardView.visibility = View.GONE
        }

    }

    private suspend fun getCurrentLocation() {

        if (ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(
               this,
                Manifest.permission.ACCESS_COARSE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) {

            return
        }


        fusedLocationProviderClient.lastLocation
            .addOnSuccessListener { location: Location? ->

                location?.let {
                    // Current location found
                    currentLatLng = LatLng(it.latitude, it.longitude)
                    getAddressFromLocation(currentLatLng)
                } ?: run {
                    // Handle case where location is null
                    Toast.makeText(this@order_fuel, "Unable to fetch current location", Toast.LENGTH_SHORT).show()
                }


            }
            .addOnFailureListener { e ->
                // Handle any errors that occurred while trying to obtain the location
                Toast.makeText(this, "Error getting current location: ${e.message}", Toast.LENGTH_SHORT).show()
            }



    }

    // Get address from location coordinates
    @OptIn(DelicateCoroutinesApi::class)
    private fun getAddressFromLocation(latLng: LatLng) {
        // Use Dispatchers.IO for network or disk I/O operations
        GlobalScope.launch(Dispatchers.IO) {
            try {
                val addresses = geocoder.getFromLocation(latLng.latitude, latLng.longitude, 1)
                if (!addresses.isNullOrEmpty()) {
                    val address = addresses[0]
                    val fullAddress = buildString {
                        append(address.getAddressLine(0)).append(", ")
                        append(address.locality).append(", ")
                        append(address.adminArea).append(", ")
                        append(address.countryName)

                    }
                    // Pass address to order_fuel activity
                    withContext(Dispatchers.Main) {
                        Log.e("Full Address", fullAddress)
                        adressSlicing(fullAddress)


                    }
                } else {
                    Log.e("LocationFragment", "No address found for the location")
                }
            } catch (e: IOException) {
                Log.e("LocationFragment", "Error getting address: ${e.message}")
            }
        }
    }

    private fun adressSlicing(address:String) {
        // Remove any leading spaces from the address
        val trimmedAddress = address.trim()

// Split the trimmed address on comma
        val addressParts = trimmedAddress.split(",")

// Remove the first element (which might contain unwanted comma and spaces)
        val cleanParts =
            addressParts.subList(1, addressParts.size)  // Uses subList for efficient slicing

// Join the remaining parts back together with commas
        val cleanAddress = cleanParts.joinToString(separator = ",")

        orderFuelBinding.userAddress.setText(cleanAddress)
    }


}
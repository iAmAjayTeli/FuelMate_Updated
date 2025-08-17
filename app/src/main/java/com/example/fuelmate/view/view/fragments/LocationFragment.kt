package com.example.fuelmate.view.view.fragments

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.location.Geocoder
import android.location.Location
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.PopupMenu
import android.widget.Toast
import androidx.core.app.ActivityCompat
import androidx.fragment.app.Fragment
import com.example.fuelmate.R
import com.example.fuelmate.view.view.activities.order_fuel
import com.example.fuelmate.util.Constants.Companion.Api_key
import com.google.android.gms.common.api.Status
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.Marker
import com.google.android.gms.maps.model.MarkerOptions
import com.google.android.libraries.places.api.Places
import com.google.android.libraries.places.api.model.Place
import com.google.android.libraries.places.api.net.PlacesClient
import com.google.android.libraries.places.widget.AutocompleteSupportFragment
import com.google.android.libraries.places.widget.listener.PlaceSelectionListener
import com.google.android.material.floatingactionbutton.FloatingActionButton
import kotlinx.coroutines.DelicateCoroutinesApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.IOException
import java.util.Locale

class LocationFragment : Fragment(), OnMapReadyCallback {
    lateinit var mGoogleMap: GoogleMap
    lateinit var autocompleteSupportFragment: AutocompleteSupportFragment
    lateinit var fusedLocationProviderClient: FusedLocationProviderClient
    private  val request_code= 101
    private lateinit var placesClient: PlacesClient
    lateinit var btnFindFuelStations: FloatingActionButton
    lateinit var btnCurrentLocation:FloatingActionButton
    private lateinit var currentLatLng: LatLng

    private lateinit var geocoder: Geocoder

    @OptIn(DelicateCoroutinesApi::class)
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_location, container, false)

        currentLatLng= LatLng(0.000, 0.000)
        geocoder = Geocoder(requireContext(), Locale.getDefault())




        btnCurrentLocation= view.findViewById(R.id.btnCurrentLocation)
        btnCurrentLocation.setOnClickListener {
            GlobalScope.launch(Dispatchers.IO) {
                getCurrentLocation()
            }

            if(currentLatLng.latitude!=0.000 && currentLatLng.longitude!=0.000){
                zoomOnMap(currentLatLng)
            }
            else{
             return@setOnClickListener

            }

        }

        // Initialize Places API
        Places.initialize(inflater.context, Api_key)
        placesClient = Places.createClient(inflater.context)


        fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(requireActivity())

        // Check location permissions and retrieve location
        checkLocationPermissionAndRetrieveLocation()



         autocompleteSupportFragment = childFragmentManager.findFragmentById(R.id.autoComplete_fragment) as AutocompleteSupportFragment

        autocompleteSupportFragment.setPlaceFields(
            listOf(
                Place.Field.ID,
                Place.Field.ADDRESS,
                Place.Field.LAT_LNG
            )
        )



        autocompleteSupportFragment.setOnPlaceSelectedListener(object : PlaceSelectionListener {
            override fun onError(status: Status) {
                Log.e("Error", "${status.statusMessage}")
                Toast.makeText(view.context, "Error in Searching", Toast.LENGTH_SHORT).show()
            }

            override fun onPlaceSelected(place: Place) {
                val add = place.address
                val id = place.id
                val latLng = place.latLng!!
                val marker = addMarker(latLng) // adding marker to the search places
                marker.title = "$add" //changing the title of the marker with the places they has been searched and selected
                marker.snippet = "$id"
                zoomOnMap(latLng)
            }

        })

        val mapFragment = childFragmentManager.findFragmentById(R.id.fragmentContainer) as SupportMapFragment

        mapFragment.getMapAsync(this)

        val mapMenuBtn = view?.findViewById<ImageButton>(R.id.menu)
        val popupMenu = PopupMenu(view.context, mapMenuBtn)
        popupMenu.menuInflater.inflate(R.menu.map_menu, popupMenu.menu)

        popupMenu.setOnMenuItemClickListener {
            changeMap(it.itemId)
            true
        }

        mapMenuBtn?.setOnClickListener {
            popupMenu.show()
        }

        return view
    }

    private fun zoomOnMap(latLng: LatLng) {
        val newLatLngZoom =
            CameraUpdateFactory.newLatLngZoom(latLng, 18f) // amount of zoom level
        mGoogleMap.animateCamera(newLatLngZoom)
    }

    private fun changeMap(itemId: Int) {
        when (itemId) {
            R.id.normalMap -> mGoogleMap.mapType = GoogleMap.MAP_TYPE_NORMAL
            R.id.hybrid -> mGoogleMap.mapType = GoogleMap.MAP_TYPE_HYBRID
            R.id.satellite -> mGoogleMap.mapType = GoogleMap.MAP_TYPE_SATELLITE
            R.id.terrain -> mGoogleMap.mapType = GoogleMap.MAP_TYPE_TERRAIN
        }
    }


    override fun onMapReady(googleMap: GoogleMap) {
        mGoogleMap = googleMap
        checkLocationPermissionAndRetrieveLocation()
    }

    // All three types of function to add three different types of marker
    private fun addMarker(position: LatLng): Marker {
        // Check if mGoogleMap is initialized
        if (!::mGoogleMap.isInitialized) {
            Log.e("LocationFragment", "Google Map is not initialized")

        }

        val marker = mGoogleMap.addMarker(
            MarkerOptions()
                .position(position)
                .title("Marker")
        )

        return marker!!
    }

    @OptIn(DelicateCoroutinesApi::class)
    private fun checkLocationPermissionAndRetrieveLocation() {
        // Check if location permissions are granted
        if (ActivityCompat.checkSelfPermission(
               requireContext(),
                Manifest.permission.ACCESS_FINE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED &&
            ActivityCompat.checkSelfPermission(
               requireContext(),
                Manifest.permission.ACCESS_COARSE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            // Request location permissions if not granted
            activity?.let {
                ActivityCompat.requestPermissions(
                    it,
                    arrayOf(Manifest.permission.ACCESS_FINE_LOCATION),
                    request_code
                )
            }




            return
        }


        // Permissions granted, attempt to get current location
        GlobalScope.launch {
            getCurrentLocation()
        }

    }
    private suspend fun getCurrentLocation() {

        // Check if mGoogleMap is initialized
        if (!::mGoogleMap.isInitialized) {
            Log.e("LocationFragment", "Google Map is not initialized")
            return
        }


        if (ActivityCompat.checkSelfPermission(
                requireContext(),
                Manifest.permission.ACCESS_FINE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(
                requireContext(),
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
                    // Add a marker at current location
                    addMarker(currentLatLng).title= "Your current Location"
                    // Move camera to current location
                    mGoogleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(currentLatLng, 18f))
                    getAddressFromLocation(currentLatLng)
                } ?: run {
                    // Handle case where location is null
                    Toast.makeText(view?.context, "Unable to fetch current location", Toast.LENGTH_SHORT).show()
                }


            }
            .addOnFailureListener { e ->
                // Handle any errors that occurred while trying to obtain the location
                Toast.makeText(view?.context, "Error getting current location: ${e.message}", Toast.LENGTH_SHORT).show()
            }



    }

    // Get address from location coordinates
    private fun getAddressFromLocation(latLng: LatLng) {
        // Use Dispatchers.IO for network or disk I/O operations
        GlobalScope.launch(Dispatchers.IO) {
            try {
                val addresses = geocoder.getFromLocation(latLng.latitude, latLng.longitude, 1)
                if (addresses != null && addresses.isNotEmpty()) {
                    val address = addresses[0]
                    val fullAddress = buildString {
                        append(address.getAddressLine(0)).append(", ")
                        append(address.locality).append(", ")
                        append(address.adminArea).append(", ")
                        append(address.countryName)

                    }
                    // Pass address to order_fuel activity
                    withContext(Dispatchers.Main) {
                        Log.e("Full Address", "$fullAddress")
                        autocompleteSupportFragment.setText(fullAddress)
//                        startOrderFuelActivity(fullAddress)
                        // Check if redirection is needed before calling the startOrderFuelActivity function

                    }
                } else {
                    Log.e("LocationFragment", "No address found for the location")
                }
            } catch (e: IOException) {
                Log.e("LocationFragment", "Error getting address: ${e.message}")
            }
        }
    }

    // Start order_fuel activity with current address
    private fun startOrderFuelActivity(address: String) {
        val intent = Intent(requireContext(), order_fuel::class.java)
        intent.putExtra("CurrentAddress", address)
        startActivity(intent)
    }


    @OptIn(DelicateCoroutinesApi::class)
    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        when(requestCode){
            request_code->
                if (grantResults.isNotEmpty() && grantResults[0] ==PackageManager.PERMISSION_GRANTED)
                {

                    GlobalScope.launch(Dispatchers.Default) {
                        getCurrentLocation()
                    }
                    // Permission granted, attempt to get current location again

                }
                else{
                    //the permisson is denied
                    Toast.makeText(view?.context, "The location permission is required to get the nearby fuel station", Toast.LENGTH_SHORT).show()
                }


        }

    }

    }

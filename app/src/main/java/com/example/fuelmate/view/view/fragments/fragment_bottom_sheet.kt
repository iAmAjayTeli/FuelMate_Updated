package com.example.fuelmate.view.view.fragments

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.widget.AppCompatButton
import androidx.cardview.widget.CardView
import androidx.lifecycle.ViewModelProvider
import com.example.fuelmate.R
import com.example.fuelmate.Repository.CartRepository
import com.example.fuelmate.adapter.AddToCartAdapter
import com.example.fuelmate.database.cart.CartDataBase
import com.example.fuelmate.models.Cart
import com.example.fuelmate.util.Constants.Companion.diseal_price
import com.example.fuelmate.util.Constants.Companion.gas_price
import com.example.fuelmate.util.Constants.Companion.petrol_price
import com.example.fuelmate.view.view.activities.CartActivity
import com.example.fuelmate.view.view.activities.FuelBuying
import com.example.fuelmate.view.view.activities.MainActivity
import com.example.fuelmate.view.view.viewModel.cart.CartViewModel
import com.example.fuelmate.view.view.viewModel.cart.ViewModelFactory
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.google.android.material.snackbar.Snackbar

class fragment_bottom_sheet : BottomSheetDialogFragment() {
    private lateinit var fuelNameTextView: TextView
    private lateinit var quantityTextView: TextView
    lateinit var fuelPrice:TextView
    lateinit var orderTable: Cart
    private var orderDataList:List<Cart> = emptyList()

    lateinit var viewModels: CartViewModel
    lateinit var orderAdapter: AddToCartAdapter
    lateinit var orderRepository: CartRepository

    companion object {
        fun newInstance(clickedBtn: String, quantity: String, personName:String, personAddress:String): fragment_bottom_sheet {
            val fragment = fragment_bottom_sheet()
            val args = Bundle()
            args.putString("clickedBtn", clickedBtn)
            args.putString("quantity", quantity)
            args.putString("personName", personName)
            args.putString("personAddress", personAddress)
            fragment.arguments = args
            return fragment
        }
    }





    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {  val view = inflater.inflate(R.layout.fragment_bottom_sheet, container, false)
        fuelNameTextView = view.findViewById(R.id.fuelName)
        quantityTextView = view.findViewById(R.id.orderFuelQuantity)
        fuelPrice=view.findViewById(R.id.fuelPrice)



        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val clickedBtn = arguments?.getString("clickedBtn")
        val quantity = arguments?.getString("quantity")
        val fuelImage= view.findViewById<ImageView>(R.id.fuelImage)
        val proceedBtn=view.findViewById<AppCompatButton>(R.id.proceed)
        val fuelQtnTxt=view.findViewById<TextView>(R.id.fuelQtyText)
        val addToCart=view.findViewById<CardView>(R.id.addToCart)



        orderRepository= CartRepository(CartDataBase(view.context))
        val factory= ViewModelFactory(orderRepository)
        viewModels= ViewModelProvider(this, factory).get(CartViewModel::class.java)



        addToCart.setOnClickListener {

            //order data
            orderTable = Cart(
                fuelImage = getDrawableResourceId(clickedBtn!!),
                fuelName = clickedBtn,
                fuelQuantity = quantity!!,
                fuelPrice = fuelPrice.text.toString()
            )

            viewModels.addToCart(orderTable)

            val intent= Intent(view.context, MainActivity::class.java)
            intent.putExtra("showSnackbar", true) // Pass a flag indicating to show the Snackbar
            startActivity(intent)

        }

        proceedBtn.setOnClickListener{

            //order data
            orderTable = Cart(
                fuelImage = getDrawableResourceId(clickedBtn!!),
                fuelName = clickedBtn,
                fuelQuantity = quantity!!,
                fuelPrice = fuelPrice.text.toString()
            )

            val intent= Intent(view.context, FuelBuying::class.java)
            intent.putExtra("orderDetails", orderTable)
            startActivity(intent)

            dismiss()


        }



        clickedBtn?.let {
            when (clickedBtn) {
                "Petrol" -> {
                    fuelImage.setImageResource(R.drawable.petrol)
                    priceCalculator(petrol_price, quantity)
                    fuelQtnTxt.text= "Litres"

                }
                "Diesel" -> {
                    fuelImage.setImageResource(R.drawable.diesel)
                    priceCalculator(diseal_price,quantity)
                    fuelQtnTxt.text= "Litres"
                }
                else -> {
                    fuelImage.setImageResource(R.drawable.gas)
                    priceCalculator(gas_price, quantity)
                    fuelQtnTxt.text= "Gallon"
                }
            }

            fuelNameTextView.text = it
        }

        quantity?.let {
            quantityTextView.text = it
        }

    }

    private fun updateTheUI() {

    }





    private fun priceCalculator(price:Double, quantity: String?){
        val totalPrice:Double= (quantity!!.toInt()) * price
        fuelPrice.text= totalPrice.toString()

    }

    private fun getDrawableResourceId(clickedBtn: String): Int {
        return when (clickedBtn) {
            "Petrol" -> R.drawable.petrol
            "Diesel" -> R.drawable.diesel
            else -> R.drawable.gas
        }
    }



}



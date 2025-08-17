package com.example.fuelmate.view.view.viewModel.cart

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fuelmate.Repository.CartRepository
import com.example.fuelmate.models.Cart
import kotlinx.coroutines.launch

class CartViewModel(private val cartRepository: CartRepository) :ViewModel() {



    fun addToCart(orderTable: Cart){
      viewModelScope.launch {
          cartRepository.addToCart(orderTable)
      }
    }

    fun deleteFromCart(orderTable: Cart){
        viewModelScope.launch {
             cartRepository.deleteFromCart(orderTable)
        }
    }


    private lateinit var getAllData:LiveData<List<Cart>>
 fun getAllOrders():LiveData<List<Cart>>{
     viewModelScope.launch {
         getAllData= cartRepository.getAllOrders()
     }

     return getAllData
 }

    private lateinit var searchData: LiveData<List<Cart>>
    fun searchTheOrder(query:String):LiveData<List<Cart>>{
        viewModelScope.launch {
            searchData= cartRepository.searchTheOrder(query)
        }
        return searchData
    }


}
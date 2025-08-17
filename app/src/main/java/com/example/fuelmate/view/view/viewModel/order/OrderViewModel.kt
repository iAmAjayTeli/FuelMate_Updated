package com.example.fuelmate.view.view.viewModel.order

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fuelmate.Repository.OrderRepository
import com.example.fuelmate.models.Cart
import com.example.fuelmate.models.Order
import kotlinx.coroutines.launch

class OrderViewModel(private val orderRepository: OrderRepository):ViewModel() {

    fun addToOrderFragment(order: Order){
        viewModelScope.launch {
            orderRepository.addToOrderFragment(order)
        }
    }

    fun deleteFromOrderFragment(order: Order){
        viewModelScope.launch {
            orderRepository.deleteFromOrderFragment(order)
        }
    }

    private lateinit var getAllData:LiveData<List<Order>>
    fun getAllOrdersFromFragment(): LiveData<List<Order>>{
        viewModelScope.launch {
            getAllData= orderRepository.getAllOrdersFromFragment()
        }

        return  getAllData
    }

    private lateinit var searchData:LiveData<List<Order>>
    fun searchOrderFromFragment(query:String):LiveData<List<Order>>{
        viewModelScope.launch {
            searchData= orderRepository.searchOrderFromFragment(query)
        }

        return searchData
    }

}
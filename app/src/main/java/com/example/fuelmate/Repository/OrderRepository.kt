package com.example.fuelmate.Repository

import androidx.lifecycle.LiveData
import com.example.fuelmate.database.order.OrderDatabase
import com.example.fuelmate.models.Order

class OrderRepository(private val orderDatabase:OrderDatabase) {


    suspend fun addToOrderFragment(order: Order)= orderDatabase.getOrderDao().addToOrderFragment(order)
    suspend fun deleteFromOrderFragment(order: Order)= orderDatabase.getOrderDao().deleteFromOrderFragment(order)
    fun getAllOrdersFromFragment(): LiveData<List<Order>> = orderDatabase.getOrderDao().getAllOrdersFromFragment()
    fun searchOrderFromFragment(query:String):LiveData<List<Order>> = orderDatabase.getOrderDao().searchOrderFromFragment(query)

}
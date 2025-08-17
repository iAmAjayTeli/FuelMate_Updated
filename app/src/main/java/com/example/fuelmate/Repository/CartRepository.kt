package com.example.fuelmate.Repository

import androidx.lifecycle.LiveData
import com.example.fuelmate.models.Cart
import com.example.fuelmate.database.cart.CartDataBase

class CartRepository(private val orderDb: CartDataBase) {

suspend fun addToCart(orderTable: Cart)= orderDb.getOrderDao().addToCart(orderTable)
    suspend fun deleteFromCart(orderTable: Cart)= orderDb.getOrderDao().deleteOrder(orderTable)
    suspend fun getAllOrders() :LiveData<List<Cart>> = orderDb.getOrderDao().getAllOrders()
    suspend fun updateTheOrder(orderTable: Cart)= orderDb.getOrderDao().updateOrder(orderTable)
    suspend fun searchTheOrder(query:String):LiveData<List<Cart>> = orderDb.getOrderDao().searchTheOrder(query)
}
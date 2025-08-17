package com.example.fuelmate.database.order

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.example.fuelmate.models.Order

@Dao
interface OrderDao {

    @Insert
    suspend fun addToOrderFragment(order: Order)

    @Delete
    suspend fun deleteFromOrderFragment(order: Order)

    @Query("SELECT * FROM `ORDER`")
    fun getAllOrdersFromFragment():LiveData<List<Order>>

    @Query("SELECT * FROM `ORDER` WHERE orderFuelName LIKE:query or orderFuelQuantity LIKE:query")
    fun searchOrderFromFragment(query:String):LiveData<List<Order>>
}
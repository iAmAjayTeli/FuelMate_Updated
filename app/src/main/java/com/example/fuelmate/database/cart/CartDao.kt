package com.example.fuelmate.database.cart

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.fuelmate.models.Cart

@Dao
interface CartDao {

@Insert(onConflict = OnConflictStrategy.REPLACE)
suspend fun addToCart(orderTable: Cart)

@Delete
suspend fun deleteOrder(orderTable: Cart)

@Update
suspend fun updateOrder(orderTable: Cart)

@Query("SELECT * FROM Order_Table")
fun getAllOrders():LiveData<List<Cart>>

@Query("SELECT * FROM order_table WHERE fuelName LIKE:query or fuelQuantity LIKE:query")
fun searchTheOrder(query:String):LiveData<List<Cart>>
}
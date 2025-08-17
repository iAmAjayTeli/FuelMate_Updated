package com.example.fuelmate.database.order

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.fuelmate.models.Order

@Database(entities = [Order::class], version = 2,exportSchema = false)
abstract class OrderDatabase :RoomDatabase() {

    abstract fun getOrderDao(): OrderDao



    companion object{
        @Volatile
        private var instance:OrderDatabase?=null
        private val LOCK=Any()

        operator fun invoke(context: Context)= instance?:
        synchronized(LOCK){
            instance ?:
            createDatabase(context).also{
                instance=it
            }

        }

        private fun createDatabase(context: Context) =
            Room.databaseBuilder(
                context.applicationContext,
                OrderDatabase::class.java,
                "Order_Placed_db")
                .fallbackToDestructiveMigration()
                .build()

    }

}
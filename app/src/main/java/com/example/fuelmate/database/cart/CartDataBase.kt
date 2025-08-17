package com.example.fuelmate.database.cart

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.fuelmate.models.Cart

@Database(entities = [Cart::class] , version = 2)
abstract class CartDataBase() :RoomDatabase() {

    abstract fun getOrderDao(): CartDao



    companion object{
        @Volatile
        private var instance: CartDataBase?=null
        private val LOCK=Any()
        private val migration_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                // Define your migration logic here
            }
        }

        operator fun invoke(context: Context)= instance ?: synchronized(LOCK){
            instance ?: createDatabase(context).also{
               instance =it
            }

        }

        private fun createDatabase(context: Context) =
            Room.databaseBuilder(
                context.applicationContext,
                CartDataBase::class.java,
                "cart_db")
                .addMigrations(migration_1_2)
                .build()

    }

}
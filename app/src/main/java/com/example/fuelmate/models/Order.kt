package com.example.fuelmate.models

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.razorpay.PaymentData

@Entity(tableName = "Order")
@TypeConverters(PaymentDataTypeConverter::class)
data class Order (
    @PrimaryKey(autoGenerate = true)
    val id:Int=0,
    val paymentData:PaymentData,
    val orderFuelName:String,
    val orderFuelImage:Int,
    val orderFuelPrice:String,
    val orderFuelQuantity:String,
    val orderFuelQuantityType:String
)

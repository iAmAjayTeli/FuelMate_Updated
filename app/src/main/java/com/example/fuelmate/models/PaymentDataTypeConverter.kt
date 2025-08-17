package com.example.fuelmate.models

import androidx.room.TypeConverter
import com.google.gson.Gson
import com.razorpay.PaymentData

class PaymentDataTypeConverter {
    @TypeConverter
    fun fromPaymentData(paymentData: PaymentData): String {
        return Gson().toJson(paymentData)
    }

    @TypeConverter
    fun toPaymentData(paymentDataString: String): PaymentData {
        return Gson().fromJson(paymentDataString, PaymentData::class.java)
    }
}
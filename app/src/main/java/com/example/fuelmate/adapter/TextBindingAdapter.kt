package com.example.fuelmate.adapter

import android.widget.TextView
import androidx.databinding.BindingAdapter

object TextBindingAdapter {

    @JvmStatic
    @BindingAdapter("paymentIdSubstring")
    fun TextView.setPaymentIdSubstring(paymentId: String?) {
        paymentId?.let {
            // Check if the paymentId starts with "pay_" and then remove it
            val modifiedPaymentId = if (it.startsWith("pay_")) it.substring(4) else it
            text = modifiedPaymentId
        }
    }
}
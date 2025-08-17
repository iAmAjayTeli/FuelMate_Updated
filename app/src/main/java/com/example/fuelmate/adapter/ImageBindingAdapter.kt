package com.example.fuelmate.adapter

import android.widget.ImageView
import androidx.databinding.BindingAdapter

object ImageBindingAdapter {
    @JvmStatic
    @BindingAdapter("app:imageResource")
    fun setImageResource(imageView: ImageView, resource: Int) {
        imageView.setImageResource(resource)
    }
}
package com.example.fuelmate.view.view.viewModel.cart

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.fuelmate.Repository.CartRepository

class ViewModelFactory(private val repository: CartRepository):ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return CartViewModel(repository) as T
    }
}
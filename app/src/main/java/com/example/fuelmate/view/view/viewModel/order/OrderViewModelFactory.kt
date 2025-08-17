package com.example.fuelmate.view.view.viewModel.order

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.fuelmate.Repository.CartRepository
import com.example.fuelmate.Repository.OrderRepository

class OrderViewModelFactory(private val repository: OrderRepository): ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return OrderViewModel(repository) as T
    }
}
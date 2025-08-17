package com.example.fuelmate.view.view.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.fuelmate.R
import com.example.fuelmate.Repository.CartRepository
import com.example.fuelmate.Repository.OrderRepository
import com.example.fuelmate.adapter.AddToCartAdapter
import com.example.fuelmate.adapter.OrderAdapter
import com.example.fuelmate.database.cart.CartDataBase
import com.example.fuelmate.database.order.OrderDatabase
import com.example.fuelmate.databinding.ActivityCartBinding
import com.example.fuelmate.databinding.FragmentOrdersBinding
import com.example.fuelmate.models.Cart
import com.example.fuelmate.models.Order
import com.example.fuelmate.view.view.viewModel.cart.CartViewModel
import com.example.fuelmate.view.view.viewModel.cart.ViewModelFactory
import com.example.fuelmate.view.view.viewModel.order.OrderViewModel
import com.example.fuelmate.view.view.viewModel.order.OrderViewModelFactory
import com.google.android.material.snackbar.Snackbar

class OrdersFragment : Fragment() {
    lateinit var binding: FragmentOrdersBinding
    lateinit var orderViewModel: OrderViewModel
    lateinit var orderAdapter: OrderAdapter
    lateinit var orderRepository: OrderRepository
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment

        binding= DataBindingUtil.inflate(inflater, R.layout.fragment_orders, container, false)





        return binding.root
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initialize()


    }

    private fun initialize(){
        orderRepository= OrderRepository(OrderDatabase(requireView().context))
        val factory= OrderViewModelFactory(orderRepository)
        orderViewModel= ViewModelProvider(this, factory).get(OrderViewModel::class.java)
        orderAdapter= OrderAdapter(requireContext(),orderViewModel)
        setUpRecyclerView()
    }


    private fun setUpRecyclerView() {
        binding.orderRecylerview.apply {
            adapter= orderAdapter
            layoutManager= LinearLayoutManager(context)
        }

        this.let {
            orderViewModel.getAllOrdersFromFragment().observe(viewLifecycleOwner, Observer {
                orderAdapter.differ.submitList(it)
                updateTheUI(it)
            })
        }
    }

    private fun updateTheUI(orderData:List<Order>) {

        binding.apply {
            if (orderData.isNotEmpty()) {
                orderCarview.visibility = View.GONE
                orderRecylerview.visibility = View.VISIBLE
            } else {
                orderCarview.visibility = View.VISIBLE
                orderRecylerview.visibility = View.GONE
            }
        }

    }


}
package com.example.fuelmate.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.AsyncListDiffer
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.example.fuelmate.databinding.AddCartItemBinding
import com.example.fuelmate.databinding.OrderFragmentItemLayoutBinding
import com.example.fuelmate.models.Cart
import com.example.fuelmate.models.Order
import com.example.fuelmate.view.view.viewModel.cart.CartViewModel
import com.example.fuelmate.view.view.viewModel.order.OrderViewModel

class OrderAdapter(val context: Context,val viewModel: OrderViewModel): RecyclerView.Adapter<OrderAdapter.ViewHolder>()
{
    inner class ViewHolder(val binding: OrderFragmentItemLayoutBinding) :RecyclerView.ViewHolder(binding.root){

    }

    private val differCallback = object : DiffUtil.ItemCallback<Order>() {
        override fun areItemsTheSame(oldItem: Order, newItem: Order): Boolean {
            return (oldItem.id == newItem.id &&
                    oldItem.paymentData == newItem.paymentData &&
                    oldItem.orderFuelImage == newItem.orderFuelImage &&
                    oldItem.orderFuelName==newItem.orderFuelName &&
                    oldItem.orderFuelPrice==newItem.orderFuelPrice &&
                    oldItem.orderFuelQuantity==newItem.orderFuelQuantity &&
                     oldItem.orderFuelQuantityType==newItem.orderFuelQuantityType)

        }

        override fun areContentsTheSame(oldItem: Order, newItem: Order): Boolean {
            return oldItem == newItem
        }


    }

    val differ= AsyncListDiffer(this, differCallback)


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(OrderFragmentItemLayoutBinding.inflate(LayoutInflater.from(parent.context), parent, false))
    }

    override fun getItemCount(): Int {
        return differ.currentList.size
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val currentPlacedData= differ.currentList[position]

        holder.binding.placedItems= currentPlacedData

       holder.binding.root.setOnClickListener {

       }

    }


}
package com.example.fuelmate.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.recyclerview.widget.AsyncListDiffer
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.example.fuelmate.databinding.AddCartItemBinding
import com.example.fuelmate.models.Cart
import com.example.fuelmate.view.view.viewModel.cart.CartViewModel

class AddToCartAdapter(val context: Context,val viewModel: CartViewModel):RecyclerView.Adapter<AddToCartAdapter.ViewHolder>(){

    inner class ViewHolder(val binding: AddCartItemBinding) :RecyclerView.ViewHolder(binding.root){

    }

    private val differCallback = object : DiffUtil.ItemCallback<Cart>() {
        override fun areItemsTheSame(oldItem: Cart, newItem: Cart): Boolean {
            return (oldItem.id == newItem.id &&
                    oldItem.fuelName == newItem.fuelName &&
                    oldItem.fuelImage == newItem.fuelImage &&
                    oldItem.fuelPrice==newItem.fuelPrice &&
                    oldItem.fuelQuantity==newItem.fuelQuantity)
        }

        override fun areContentsTheSame(oldItem: Cart, newItem: Cart): Boolean {
            return oldItem == newItem
        }


    }

    val differ= AsyncListDiffer(this, differCallback)


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(AddCartItemBinding.inflate(LayoutInflater.from(parent.context), parent, false))
    }

    override fun getItemCount(): Int {
        return differ.currentList.size
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
       val currentFuelData= differ.currentList[position]

        holder.binding.orderDetails= currentFuelData

       holder.binding.deleteBtn.setOnClickListener{
          showDeleteConfirmationDialog(currentFuelData)

       }
    }

    private fun showDeleteConfirmationDialog(item: Cart) {
        val builder = AlertDialog.Builder(context)
        builder.setTitle("Confirm Deletion")
        builder.setMessage("Are you sure you want to remove this item from the cart?")
        builder.setPositiveButton("Yes") { dialog, _ ->
            viewModel.deleteFromCart(item)
            dialog.dismiss()
        }
        builder.setNegativeButton("No") { dialog, _ ->
            dialog.dismiss()
        }
        val dialog = builder.create()
        dialog.show()
    }
}
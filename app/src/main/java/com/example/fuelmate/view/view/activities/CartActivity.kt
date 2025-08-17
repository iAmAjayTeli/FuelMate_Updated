package com.example.fuelmate.view.view.activities

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.fuelmate.R
import com.example.fuelmate.Repository.CartRepository
import com.example.fuelmate.adapter.AddToCartAdapter
import com.example.fuelmate.database.cart.CartDataBase
import com.example.fuelmate.databinding.ActivityCartBinding
import com.example.fuelmate.models.Cart
import com.example.fuelmate.view.view.viewModel.cart.CartViewModel
import com.example.fuelmate.view.view.viewModel.cart.ViewModelFactory
import com.google.android.material.snackbar.Snackbar

class CartActivity : AppCompatActivity() {
    lateinit var binding:ActivityCartBinding
    lateinit var orderViewModel: CartViewModel
    lateinit var orderAdapter: AddToCartAdapter
    lateinit var orderRepository: CartRepository



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_cart)

        binding=DataBindingUtil.setContentView(this, R.layout.activity_cart)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Set status bar color
        window.statusBarColor = getColor(R.color.blue)

        // Set navigation bar color
        window.navigationBarColor = ContextCompat.getColor(this, R.color.blue)


        initialize()

        binding.back.setOnClickListener{
            val intent=Intent(this@CartActivity, MainActivity::class.java)
            startActivity(intent)
            finish()
        }



        val itemTouchHelperCallback = object : ItemTouchHelper.SimpleCallback(
            ItemTouchHelper.DOWN or ItemTouchHelper.UP,
            ItemTouchHelper.RIGHT or ItemTouchHelper.LEFT
        ) {
            override fun onMove(
                recyclerView: RecyclerView,
                viewHolder: RecyclerView.ViewHolder,
                target: RecyclerView.ViewHolder
            ): Boolean {
                return false
            }

            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
                val position = viewHolder.adapterPosition
                val item = orderAdapter.differ.currentList[position]
                orderViewModel.deleteFromCart(item)
                Snackbar.make(findViewById(android.R.id.content), "Removed from the favourite", Snackbar.LENGTH_LONG).apply {
                    setAction("Undo") {
                        orderViewModel.addToCart(item)
                    }
                    show()
                }
            }

        }

        ItemTouchHelper(itemTouchHelperCallback).apply {
            attachToRecyclerView(binding.cartRecyclerView)
        }

    }


    private fun initialize(){
        orderRepository= CartRepository(CartDataBase(this))
        val factory= ViewModelFactory(orderRepository)
        orderViewModel= ViewModelProvider(this, factory).get(CartViewModel::class.java)
        orderAdapter= AddToCartAdapter(this,orderViewModel)
        setUpRecyclerView()
    }



    private fun setUpRecyclerView() {
           binding.cartRecyclerView.apply {
               adapter= orderAdapter
               layoutManager=LinearLayoutManager(context)
           }

          this.let {
              orderViewModel.getAllOrders().observe(this, Observer {
                   orderAdapter.differ.submitList(it)
                  updateTheUI(it)
              })
          }
    }

    private fun updateTheUI(orderData:List<Cart>) {

        binding.apply {
            if (orderData.isNotEmpty()) {
                cardview.visibility = View.GONE
                cartRecyclerView.visibility = View.VISIBLE
            } else {
                cardview.visibility = View.VISIBLE
                cartRecyclerView.visibility = View.GONE
            }
        }

    }



}
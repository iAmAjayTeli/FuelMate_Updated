package com.example.fuelmate.view.view.activities

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.content.ContextCompat
import androidx.core.graphics.drawable.DrawableCompat
import androidx.core.view.GravityCompat
import androidx.databinding.DataBindingUtil
import androidx.drawerlayout.widget.DrawerLayout
import androidx.fragment.app.Fragment
import com.example.fuelmate.R
import com.example.fuelmate.databinding.ActivityMainBinding
import com.example.fuelmate.view.view.fragments.AboutUsFragment
import com.example.fuelmate.view.view.fragments.HomeFragment
import com.example.fuelmate.view.view.fragments.LocationFragment
import com.example.fuelmate.view.view.fragments.OrdersFragment
import com.example.fuelmate.view.view.fragments.ProfileFragment
import com.example.fuelmate.view.view.fragments.TermsCondition
import com.example.fuelmate.view.view.fragments.profileFragmentHandler.LogoutHandler
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.navigation.NavigationView
import com.google.android.material.snackbar.Snackbar
import java.util.Objects

class MainActivity : AppCompatActivity() {
    lateinit var bottomNavigation: BottomNavigationView
    lateinit var drawerLayout: DrawerLayout
    lateinit var actionBarDrawerToggle: ActionBarDrawerToggle
    lateinit var navigationView: NavigationView
    lateinit var toolbar: Toolbar
    lateinit var binding: ActivityMainBinding
    lateinit var logoutHandler: LogoutHandler


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        binding = DataBindingUtil.setContentView(this, R.layout.activity_main)
        logoutHandler = LogoutHandler(this)
        bottomNavigation = findViewById(R.id.bottomNavigationView)
        drawerLayout = findViewById(R.id.drawerLayout)
        navigationView = findViewById(R.id.navigationDrawer)
        toolbar = findViewById(R.id.toolbar)

        setSupportActionBar(toolbar)

        // Get the support action bar
        val actionBar = supportActionBar

        // Set the custom drawable with the desired color
        val cartDrawable = ContextCompat.getDrawable(this, R.drawable.cart)?.apply {
            // Apply the desired color to the drawable
            DrawableCompat.setTint(this, ContextCompat.getColor(this@MainActivity, R.color.white))
        }


        // Set the custom drawable with the desired color
        val notificationDrawable = ContextCompat.getDrawable(this, R.drawable.ic_notifications_black_24dp)?.apply {
            // Apply the desired color to the drawable
            DrawableCompat.setTint(this, ContextCompat.getColor(this@MainActivity, R.color.white))
        }







        // Check if the flag is set to show the Snack bar
        if (intent.getBooleanExtra("showSnackbar", false)) {
            Snackbar.make(findViewById(android.R.id.content), "The items is added into the cart", Snackbar.LENGTH_SHORT).show()
        }




        val navMenu = navigationView.menu

        val logoutItem =
            navMenu.findItem(R.id.logout) // Replace R.id.nav_logout with your Logout item ID
        logoutItem.setOnMenuItemClickListener { item ->
            logoutHandler.logoutBtnClick(item.actionView)
            true
        }
        val toggle = ActionBarDrawerToggle(
            this,
            drawerLayout,
            toolbar,
            R.string.open_drawer,
            R.string.close_drawer
        )
        drawerLayout.addDrawerListener(toggle)
        toggle.syncState()



        // Attach a listener to handle item clicks
        bottomNavigation.setOnNavigationItemSelectedListener(BottomNavigationView.OnNavigationItemSelectedListener { item: MenuItem ->
            var selectedFragment: Fragment? = null
            var title: String? = null

            // Check which item was clicked
            when (item.itemId) {
                R.id.home_nav -> {
                    selectedFragment = HomeFragment()
                    title = "Home"
                    supportActionBar?.show()
                }
                R.id.Location_nav -> {
                    selectedFragment = LocationFragment()
                    supportActionBar?.hide()
                }
                R.id.orders_nav -> {
                    selectedFragment = OrdersFragment()
                    supportActionBar?.hide()
                }
                R.id.Profile_nav -> {
                    selectedFragment = ProfileFragment()
                    supportActionBar?.hide()

                }
            }

            // Set the title for the ActionBar
            supportActionBar?.title = title

            // Replace the content frame with the selected fragment
            supportFragmentManager.beginTransaction()
                .replace(R.id.flFragment, selectedFragment!!)
                .commit()
            true
        })

        // Set the default fragment (e.g., HomeFragment) when the activity starts
        supportFragmentManager.beginTransaction()
            .replace(R.id.flFragment, HomeFragment())
            .commit()

        // Set up side navigation drawer
        actionBarDrawerToggle = ActionBarDrawerToggle(
            this,
            drawerLayout,
            R.string.open_drawer,
            R.string.close_drawer
        )
        drawerLayout.addDrawerListener(actionBarDrawerToggle)
        actionBarDrawerToggle.syncState()

        // Enable the hamburger icon in the ActionBar/Toolbar
        Objects.requireNonNull(supportActionBar!!).setDisplayHomeAsUpEnabled(true)
        supportActionBar!!.setHomeButtonEnabled(true)
        navigationView.setNavigationItemSelectedListener(NavigationView.OnNavigationItemSelectedListener { item: MenuItem ->
            var selectedFragment: Fragment? = null
            // Handle side navigation item clicks
            if (item.itemId == R.id.Home) {
                selectedFragment = HomeFragment()
                bottomNavigation.selectedItemId= R.id.Home
            } else if (item.itemId == R.id.Location) {
                selectedFragment = LocationFragment()
                bottomNavigation.selectedItemId= R.id.Location_nav
                actionBar?.hide()
            } else if (item.itemId == R.id.orders) {
                selectedFragment = OrdersFragment()
                bottomNavigation.selectedItemId= R.id.orders_nav
                actionBar?.hide()
            } else if (item.itemId == R.id.profile) {
                selectedFragment = ProfileFragment()
                bottomNavigation.selectedItemId= R.id.Profile_nav
                actionBar?.hide()
            } else if (item.itemId == R.id.terms) {
                selectedFragment = TermsCondition()
                actionBar?.hide()
            } else if (item.itemId == R.id.aboutus) {
                selectedFragment = AboutUsFragment()
                actionBar?.hide()
            }


            // Replace the content frame with the selected fragment
            if (selectedFragment != null) {
                supportFragmentManager.beginTransaction()
                    .replace(R.id.flFragment, selectedFragment!!)
                    .commit()
            }
            drawerLayout.closeDrawers()
            true
        })
    }

    private fun navigateToOrderFragment() {
        // Replace the content frame with the OrdersFragment
        val fragmentTransaction = supportFragmentManager.beginTransaction()
        fragmentTransaction.replace(R.id.flFragment, OrdersFragment())
        fragmentTransaction.commit()
    }



    @Deprecated("Deprecated in Java")
    override fun onBackPressed() {
        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
            // If the navigation drawer is open, close it
            drawerLayout.closeDrawer(GravityCompat.START)
        } else {
            // Otherwise, handle the back button press as usual
            super.onBackPressed()
        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.cart -> {
                // Start the Cart activity when the cart menu item is clicked
                startActivity(Intent(this, CartActivity::class.java))
                true
            }
            else -> {
                // Pass the event to the ActionBarDrawerToggle if it's not for the cart menu item
                if (actionBarDrawerToggle.onOptionsItemSelected(item)) {
                    true
                } else {
                    super.onOptionsItemSelected(item)
                }
            }
        }
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menu.clear()
        menuInflater.inflate(R.menu.home_menu, menu)
        return true
    }

}
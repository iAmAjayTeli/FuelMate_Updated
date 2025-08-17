package com.example.fuelmate.view.view.fragments.profileFragmentHandler

import android.content.Context
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import com.example.fuelmate.R
import com.example.fuelmate.databinding.FragmentProfileBinding
import com.example.fuelmate.view.view.fragments.AboutUsFragment
import com.example.fuelmate.view.view.fragments.Profile_update
import com.example.fuelmate.view.view.fragments.SettingFragment
import com.example.fuelmate.view.view.fragments.TermsCondition

class ProfileItemClickHandler(
    private val context: Context,
    private val binding: FragmentProfileBinding,
    private val fragmentManager: FragmentManager,
    private val logoutHandler: LogoutHandler
) {
    private var fragment: Fragment? = null
    fun itemClick(view: View) {
        val id = view.id
        if (id == R.id.profile) {
            fragment = Profile_update()

        } else if (id == R.id.termsCondition) {
            fragment = TermsCondition()
        } else if (id == R.id.setting) {
            fragment = SettingFragment()
        } else if (id == R.id.AboutUs) {
            fragment = AboutUsFragment()
        } else if (id == R.id.logout) {
            logoutHandler.logoutBtnClick(view)
        }
        if (fragment != null) {
            val transaction = fragmentManager.beginTransaction()
            transaction.replace(R.id.flFragment, fragment!!)
                .addToBackStack("$fragment")
            transaction.commit()
        }
    }
}

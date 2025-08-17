package com.example.fuelmate.view.view.fragments

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.fuelmate.R
import mehdi.sakout.aboutpage.AboutPage
import mehdi.sakout.aboutpage.Element
import java.util.Calendar

class AboutUsFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_about_us, container, false)
        return AboutPage(context)
            .isRTL(false)
            .setDescription(getString(R.string.app_description))
            .addItem(Element().setTitle("Version 1.0"))
            .addGroup("CONNECT WITH US!")
            .setImage(R.drawable.aboutus)
            .addFacebook("ajaygup9821")
            .addGitHub("iAmAjayTeli")
            .addTwitter("iAmAjayTeli")
            .addEmail("a9821444916@gmail.com ")
            .addWebsite("Your website/")
            .addYoutube("UCjqcSZoiyV8-L7okSf3lulQ") //Enter your youtube link here (replace with my channel link)
            .addPlayStore("com.example.yourprojectname") //Replace all this with your package name
            .addInstagram("emulator_running") //Your instagram id
            .addItem(createCopyright())
            .create()
    }

    private fun createCopyright(): Element {
        val copyright = Element()
        @SuppressLint("DefaultLocale") val copyrightString =
            String.format("Copyright 2023 by Ajay Gupta", Calendar.getInstance()[Calendar.YEAR])
        copyright.setTitle(copyrightString)
        // copyright.setIcon(R.mipmap.ic_launcher);
        copyright.setGravity(Gravity.CENTER)
        copyright.setOnClickListener {
            Toast.makeText(activity, copyrightString, Toast.LENGTH_SHORT).show()
        }
        return copyright
    }
}
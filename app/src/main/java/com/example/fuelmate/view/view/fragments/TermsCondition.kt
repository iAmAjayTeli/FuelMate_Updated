package com.example.fuelmate.view.view.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.webkit.WebView
import androidx.fragment.app.Fragment
import com.example.fuelmate.R

class TermsCondition : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val rootView = inflater.inflate(R.layout.fragment_terms_condition, container, false)

        val webView: WebView = rootView.findViewById(R.id.termsAndConditionsWebView)
//         Load HTML content from assets
        webView.loadUrl("file:///android_asset/terms_and_condition.html");



        return rootView
    }
}
package com.whatsappclone

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment

class StatusFragment : Fragment() {
    
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        val textView = TextView(requireContext())
        textView.text = "Status updates will appear here"
        textView.textSize = 16f
        textView.setPadding(32, 32, 32, 32)
        textView.gravity = android.view.Gravity.CENTER
        return textView
    }
}
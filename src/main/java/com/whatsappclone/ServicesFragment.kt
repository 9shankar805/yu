package com.whatsappclone

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment

class ServicesFragment : Fragment() {
    
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val view = inflater.inflate(R.layout.fragment_services, container, false)
        
        view.findViewById<View>(R.id.memory_service)?.setOnClickListener {
            startActivity(android.content.Intent(context, MemoryKeeperActivity::class.java))
        }
        
        view.findViewById<View>(R.id.calendar_service)?.setOnClickListener {
            startActivity(android.content.Intent(context, DateSaverActivity::class.java))
        }
        
        return view
    }
}
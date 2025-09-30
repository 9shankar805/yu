package com.whatsappclone

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.whatsappclone.databinding.ItemDateBinding
import java.text.SimpleDateFormat
import java.util.*

class DateAdapter(private val dates: List<SavedDate>) : RecyclerView.Adapter<DateAdapter.DateViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DateViewHolder {
        val binding = ItemDateBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return DateViewHolder(binding)
    }

    override fun onBindViewHolder(holder: DateViewHolder, position: Int) {
        holder.bind(dates[position])
    }

    override fun getItemCount() = dates.size

    inner class DateViewHolder(private val binding: ItemDateBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(savedDate: SavedDate) {
            binding.apply {
                textViewTitle.text = "${savedDate.emoji} ${savedDate.title}"
                textViewDate.text = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault()).format(Date(savedDate.date))
                textViewMessage.text = savedDate.autoMessage
                
                val daysLeft = ((savedDate.date - System.currentTimeMillis()) / (1000 * 60 * 60 * 24)).toInt()
                textViewDaysLeft.text = if (daysLeft > 0) "$daysLeft days left" else "Today!"
            }
        }
    }
}
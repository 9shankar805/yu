package com.whatsappclone

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.whatsappclone.databinding.ActivityDateSaverBinding
import java.util.*

class DateSaverActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDateSaverBinding
    private lateinit var dateAdapter: DateAdapter
    private val savedDates = mutableListOf<SavedDate>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDateSaverBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Date Saver"

        setupRecyclerView()
        loadSampleDates()

        binding.fabAddDate.setOnClickListener {
            // TODO: Open add date dialog
        }

        binding.toolbar.setNavigationOnClickListener {
            finish()
        }
    }

    private fun setupRecyclerView() {
        dateAdapter = DateAdapter(savedDates)
        binding.recyclerViewDates.apply {
            layoutManager = LinearLayoutManager(this@DateSaverActivity)
            adapter = dateAdapter
        }
    }

    private fun loadSampleDates() {
        val calendar = Calendar.getInstance()
        calendar.add(Calendar.DAY_OF_YEAR, 30)
        
        savedDates.addAll(listOf(
            SavedDate("Mom's Birthday", "🎂", calendar.timeInMillis, "Happy Birthday Mom! 🎉"),
            SavedDate("Anniversary", "💕", calendar.timeInMillis + 86400000, "Happy Anniversary! ❤️"),
            SavedDate("Friend's Wedding", "💒", calendar.timeInMillis + 172800000, "Congratulations! 🎊")
        ))
        dateAdapter.notifyDataSetChanged()
    }

    private fun scheduleNotification(savedDate: SavedDate) {
        val alarmManager = getSystemService(Context.ALARM_SERVICE) as AlarmManager
        val intent = Intent(this, DateReminderReceiver::class.java).apply {
            putExtra("title", savedDate.title)
            putExtra("message", savedDate.autoMessage)
        }
        val pendingIntent = PendingIntent.getBroadcast(this, savedDate.hashCode(), intent, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
        
        alarmManager.setExact(AlarmManager.RTC_WAKEUP, savedDate.date, pendingIntent)
    }
}

data class SavedDate(
    val title: String,
    val emoji: String,
    val date: Long,
    val autoMessage: String,
    val imagePath: String = ""
)
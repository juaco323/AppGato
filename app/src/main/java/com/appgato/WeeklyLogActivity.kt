package com.appgato

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.appgato.data.AppDatabase
import com.appgato.data.DailyLog
import com.appgato.databinding.ActivityWeeklyLogBinding

class WeeklyLogActivity : AppCompatActivity() {

    private lateinit var binding: ActivityWeeklyLogBinding
    private lateinit var database: AppDatabase
    private lateinit var adapter: WeeklyLogAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWeeklyLogBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = getString(R.string.weekly_log)

        database = AppDatabase.getDatabase(this)
        adapter = WeeklyLogAdapter()

        binding.rvWeeklyLog.layoutManager = LinearLayoutManager(this)
        binding.rvWeeklyLog.adapter = adapter

        loadWeeklyLog()
    }

    private fun loadWeeklyLog() {
        database.dailyLogDao().getAllLogs().observe(this) { logs ->
            adapter.submitList(logs)
            
            if (logs.isEmpty()) {
                binding.tvEmptyMessage.visibility = View.VISIBLE
                binding.rvWeeklyLog.visibility = View.GONE
            } else {
                binding.tvEmptyMessage.visibility = View.GONE
                binding.rvWeeklyLog.visibility = View.VISIBLE
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}

class WeeklyLogAdapter : RecyclerView.Adapter<WeeklyLogAdapter.ViewHolder>() {

    private var logs = listOf<DailyLog>()

    fun submitList(list: List<DailyLog>) {
        // Ordenar cronológicamente por fecha (más reciente primero)
        logs = list.sortedByDescending { it.date }
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_daily_log, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(logs[position])
    }

    override fun getItemCount() = logs.size

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val tvDayName: TextView = view.findViewById(R.id.tvDayName)
        private val tvPortions: TextView = view.findViewById(R.id.tvPortions)
        private val tvDate: TextView = view.findViewById(R.id.tvDate)

        fun bind(log: DailyLog) {
            tvDayName.text = log.dayName
            tvPortions.text = "${log.portionsCount}"
            tvDate.text = log.date
        }
    }
}

package com.appgato

import android.app.TimePickerDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.appgato.data.AppDatabase
import com.appgato.data.MealTime
import com.appgato.data.PreferencesManager
import com.appgato.databinding.ActivityMealTimesBinding
import com.appgato.notifications.NotificationHelper
import kotlinx.coroutines.launch
import java.util.*

class MealTimesActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMealTimesBinding
    private lateinit var database: AppDatabase
    private lateinit var prefsManager: PreferencesManager
    private lateinit var notificationHelper: NotificationHelper
    private lateinit var adapter: MealTimeAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMealTimesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = getString(R.string.meal_times)

        database = AppDatabase.getDatabase(this)
        prefsManager = PreferencesManager(this)
        notificationHelper = NotificationHelper(this)

        adapter = MealTimeAdapter(
            onDelete = { mealTime -> deleteMealTime(mealTime) },
            onEdit = { mealTime -> editMealTime(mealTime) }
        )

        binding.rvMealTimes.layoutManager = LinearLayoutManager(this)
        binding.rvMealTimes.adapter = adapter

        binding.btnAddMealTime.setOnClickListener {
            showTimePickerDialog()
        }

        loadMealTimes()
    }

    private fun loadMealTimes() {
        database.mealTimeDao().getAllMealTimes().observe(this) { mealTimes ->
            adapter.submitList(mealTimes)
        }
    }

    private fun showTimePickerDialog(mealTime: MealTime? = null) {
        val calendar = Calendar.getInstance()
        val hour = mealTime?.hour ?: calendar.get(Calendar.HOUR_OF_DAY)
        val minute = mealTime?.minute ?: calendar.get(Calendar.MINUTE)

        TimePickerDialog(this, { _, selectedHour, selectedMinute ->
            lifecycleScope.launch {
                try {
                    val newMealTime = MealTime(
                        id = mealTime?.id ?: 0,
                        hour = selectedHour,
                        minute = selectedMinute
                    )
                    
                    // Insertar/actualizar en base de datos
                    if (mealTime == null) {
                        // Insert devuelve el ID generado (Long)
                        val insertedId: Long = database.mealTimeDao().insert(newMealTime)
                        val savedMealTime = newMealTime.copy(id = insertedId.toInt())
                        
                        // Programar notificación con el ID correcto
                        val catName = prefsManager.catName
                        notificationHelper.scheduleNotification(savedMealTime, catName)
                    } else {
                        // Update usa el ID existente
                        database.mealTimeDao().update(newMealTime)
                        
                        // Cancelar notificación anterior y programar nueva
                        val catName = prefsManager.catName
                        notificationHelper.cancelNotification(newMealTime.id)
                        notificationHelper.scheduleNotification(newMealTime, catName)
                    }
                    
                } catch (e: Exception) {
                    e.printStackTrace()
                    runOnUiThread {
                        AlertDialog.Builder(this@MealTimesActivity)
                            .setTitle("Error")
                            .setMessage("No se pudo guardar el horario: ${e.message}")
                            .setPositiveButton("OK", null)
                            .show()
                    }
                }
            }
        }, hour, minute, true).show()
    }

    private fun editMealTime(mealTime: MealTime) {
        showTimePickerDialog(mealTime)
    }

    private fun deleteMealTime(mealTime: MealTime) {
        AlertDialog.Builder(this)
            .setTitle("Eliminar horario")
            .setMessage("¿Deseas eliminar este horario de comida?")
            .setPositiveButton("Eliminar") { _, _ ->
                lifecycleScope.launch {
                    database.mealTimeDao().delete(mealTime)
                    notificationHelper.cancelNotification(mealTime.id)
                }
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}

class MealTimeAdapter(
    private val onDelete: (MealTime) -> Unit,
    private val onEdit: (MealTime) -> Unit
) : RecyclerView.Adapter<MealTimeAdapter.ViewHolder>() {

    private var mealTimes = listOf<MealTime>()

    fun submitList(list: List<MealTime>) {
        mealTimes = list.sortedWith(compareBy({ it.hour }, { it.minute }))
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_meal_time, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(mealTimes[position])
    }

    override fun getItemCount() = mealTimes.size

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val tvTime: TextView = view.findViewById(R.id.tvMealTime)
        private val btnEdit: Button = view.findViewById(R.id.btnEditTime)
        private val btnDelete: Button = view.findViewById(R.id.btnDeleteTime)

        fun bind(mealTime: MealTime) {
            tvTime.text = String.format(Locale.getDefault(), "%02d:%02d", mealTime.hour, mealTime.minute)
            btnEdit.setOnClickListener { onEdit(mealTime) }
            btnDelete.setOnClickListener { onDelete(mealTime) }
        }
    }
}

package com.appgato

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.appgato.data.PreferencesManager
import com.appgato.databinding.ActivityPortionsPerDayBinding

class PortionsPerDayActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPortionsPerDayBinding
    private lateinit var prefsManager: PreferencesManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPortionsPerDayBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = getString(R.string.portions_per_day)

        prefsManager = PreferencesManager(this)
        updateDisplay()

        binding.btnMinusPortions.setOnClickListener {
            var portions = prefsManager.portionsPerDay
            if (portions > 1) {
                portions--
                prefsManager.portionsPerDay = portions
                updateDisplay()
            }
        }

        binding.btnPlusPortions.setOnClickListener {
            var portions = prefsManager.portionsPerDay
            portions++
            prefsManager.portionsPerDay = portions
            updateDisplay()
        }

        binding.btnSavePortions.setOnClickListener {
            // Guardar y mostrar confirmación
            androidx.appcompat.app.AlertDialog.Builder(this)
                .setTitle("Guardado")
                .setMessage("Porciones por día actualizado: ${prefsManager.portionsPerDay}")
                .setPositiveButton("OK") { _, _ ->
                    finish()
                }
                .show()
        }
    }

    private fun updateDisplay() {
        binding.tvPortionsPerDay.text = prefsManager.portionsPerDay.toString()
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}

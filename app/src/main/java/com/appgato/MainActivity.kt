package com.appgato

import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.animation.OvershootInterpolator
import android.widget.EditText
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.appgato.data.*
import com.appgato.databinding.ActivityMainBinding
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var prefsManager: PreferencesManager
    private lateinit var database: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        prefsManager = PreferencesManager(this)
        database = AppDatabase.getDatabase(this)

        // Verificar primera ejecución
        if (prefsManager.isFirstRun) {
            showCatNameDialog()
        } else {
            setupUI()
            animateEntry()
        }

        binding.btnMinus.setOnClickListener {
            var current = prefsManager.currentPortions
            if (current > 0) {
                current--
                prefsManager.currentPortions = current
                updatePortionsDisplay()
                animateButton(it)
            }
        }

        binding.btnPlus.setOnClickListener {
            var current = prefsManager.currentPortions
            current++
            prefsManager.currentPortions = current
            updatePortionsDisplay()
            animateButton(it)
        }

        binding.btnSave.setOnClickListener {
            animateButton(it)
            saveCurrentDay()
        }

        binding.btnMenu.setOnClickListener {
            animateButton(it)
            val intent = Intent(this, MenuActivity::class.java)
            startActivity(intent)
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left)
        }
    }
    
    private fun animateEntry() {
        // Animar icono del gato superior
        binding.ivCatIcon.alpha = 0f
        binding.ivCatIcon.scaleX = 0.5f
        binding.ivCatIcon.scaleY = 0.5f
        binding.ivCatIcon.animate()
            .alpha(1f)
            .scaleX(1f)
            .scaleY(1f)
            .setDuration(600)
            .setInterpolator(OvershootInterpolator(1.2f))
            .start()
        
        // Animar nombre del gato
        binding.tvCatName.alpha = 0f
        binding.tvCatName.translationY = -20f
        binding.tvCatName.animate()
            .alpha(1f)
            .translationY(0f)
            .setDuration(500)
            .setStartDelay(200)
            .start()
        
        // Animar card del contador con efecto de entrada
        binding.cardCounter.alpha = 0f
        binding.cardCounter.scaleX = 0.8f
        binding.cardCounter.scaleY = 0.8f
        binding.cardCounter.animate()
            .alpha(1f)
            .scaleX(1f)
            .scaleY(1f)
            .setDuration(700)
            .setStartDelay(300)
            .setInterpolator(OvershootInterpolator(0.8f))
            .start()
        
        // Animar decoración del gato (si existe)
        try {
            binding.ivCatDecoration?.let { catDecoration ->
                catDecoration.alpha = 0f
                catDecoration.scaleX = 0.3f
                catDecoration.scaleY = 0.3f
                catDecoration.rotation = -45f
                catDecoration.animate()
                    .alpha(1f)
                    .scaleX(1f)
                    .scaleY(1f)
                    .rotation(0f)
                    .setDuration(800)
                    .setStartDelay(700)
                    .setInterpolator(OvershootInterpolator(1.5f))
                    .start()
            }
        } catch (e: Exception) {
            // Si la decoración no existe, continuar sin ella
        }
        
        // Animar botón guardar
        binding.btnSave.alpha = 0f
        binding.btnSave.translationY = 40f
        binding.btnSave.animate()
            .alpha(1f)
            .translationY(0f)
            .setDuration(600)
            .setStartDelay(500)
            .setInterpolator(OvershootInterpolator())
            .start()
            
        // Animar botón menú
        binding.btnMenu.alpha = 0f
        binding.btnMenu.translationY = 40f
        binding.btnMenu.animate()
            .alpha(1f)
            .translationY(0f)
            .setDuration(600)
            .setStartDelay(600)
            .setInterpolator(OvershootInterpolator())
            .start()
    }
    
    private fun animateButton(view: View) {
        // Animación más suave y minimalista
        val scaleX = ObjectAnimator.ofFloat(view, "scaleX", 1f, 0.92f, 1.05f, 1f)
        val scaleY = ObjectAnimator.ofFloat(view, "scaleY", 1f, 0.92f, 1.05f, 1f)
        
        AnimatorSet().apply {
            playTogether(scaleX, scaleY)
            duration = 400
            start()
        }
    }

    override fun onResume() {
        super.onResume()
        if (!prefsManager.isFirstRun) {
            setupUI()
        }
    }

    private fun showCatNameDialog() {
        val input = EditText(this).apply {
            hint = "Nombre del gato"
        }

        AlertDialog.Builder(this)
            .setTitle(R.string.cat_name_prompt)
            .setView(input)
            .setCancelable(false)
            .setPositiveButton(R.string.save) { _, _ ->
                val name = input.text.toString().trim()
                if (name.isNotEmpty()) {
                    prefsManager.catName = name
                    prefsManager.isFirstRun = false
                    setupUI()
                } else {
                    showCatNameDialog()
                }
            }
            .show()
    }

    private fun setupUI() {
        binding.tvCatName.text = "${getString(R.string.cat_name)} ${prefsManager.catName}"
        updatePortionsDisplay()
    }

    private fun updatePortionsDisplay() {
        val newValue = prefsManager.currentPortions.toString()
        
        // Animación del contador con rotación y pulso
        val currentCount = binding.tvPortionsCount
        
        // Animación de pulso y rotación
        currentCount.animate()
            .scaleX(1.3f)
            .scaleY(1.3f)
            .rotation(5f)
            .setDuration(200)
            .withEndAction {
                currentCount.text = newValue
                currentCount.animate()
                    .scaleX(1f)
                    .scaleY(1f)
                    .rotation(0f)
                    .setDuration(300)
                    .setInterpolator(OvershootInterpolator(1.5f))
                    .start()
            }
            .start()
            
        // Animar también la decoración del gato (si existe)
        try {
            binding.ivCatDecoration?.animate()
                ?.scaleX(1.15f)
                ?.scaleY(1.15f)
                ?.setDuration(200)
                ?.withEndAction {
                    binding.ivCatDecoration?.animate()
                        ?.scaleX(1f)
                        ?.scaleY(1f)
                        ?.setDuration(300)
                        ?.setInterpolator(OvershootInterpolator())
                        ?.start()
                }
                ?.start()
        } catch (e: Exception) {
            // Si la decoración no existe, continuar sin ella
        }
    }

    private fun saveCurrentDay() {
        lifecycleScope.launch {
            val today = getCurrentDateString()
            val dayName = getCurrentDayName()
            val portions = prefsManager.currentPortions

            val existingLog = database.dailyLogDao().getLogByDate(today)
            if (existingLog != null) {
                database.dailyLogDao().update(existingLog.copy(portionsCount = portions))
            } else {
                database.dailyLogDao().insert(
                    DailyLog(
                        date = today,
                        dayName = dayName,
                        portionsCount = portions
                    )
                )
            }

            // Eliminar logs antiguos (mantener solo 7 días)
            database.dailyLogDao().deleteOldLogs()

            // Mostrar mensaje
            runOnUiThread {
                AlertDialog.Builder(this@MainActivity)
                    .setTitle("Guardado")
                    .setMessage("Registro del día actualizado")
                    .setPositiveButton("OK", null)
                    .show()
            }
        }
    }
}

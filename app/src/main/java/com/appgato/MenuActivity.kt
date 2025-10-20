package com.appgato

import android.animation.ObjectAnimator
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.animation.OvershootInterpolator
import androidx.appcompat.app.AppCompatActivity
import com.appgato.databinding.ActivityMenuBinding

class MenuActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMenuBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMenuBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Animar entrada del menú
        animateMenuEntry()

        binding.btnPortionsPerDay.setOnClickListener {
            animateCardClick(binding.cardPortionsPerDay)
            startActivityWithTransition(PortionsPerDayActivity::class.java)
        }

        binding.btnMealTimes.setOnClickListener {
            animateCardClick(binding.cardMealTimes)
            startActivityWithTransition(MealTimesActivity::class.java)
        }

        binding.btnWeeklyLog.setOnClickListener {
            animateCardClick(binding.cardWeeklyLog)
            startActivityWithTransition(WeeklyLogActivity::class.java)
        }

        binding.btnNotifications.setOnClickListener {
            animateCardClick(binding.cardNotifications)
            startActivityWithTransition(NotificationsActivity::class.java)
        }
    }
    
    private fun animateMenuEntry() {
        // Animar icono
        binding.ivMenuIcon.alpha = 0f
        binding.ivMenuIcon.scaleX = 0.5f
        binding.ivMenuIcon.scaleY = 0.5f
        binding.ivMenuIcon.animate()
            .alpha(1f)
            .scaleX(1f)
            .scaleY(1f)
            .setDuration(400)
            .setInterpolator(OvershootInterpolator())
            .start()
        
        // Animar título
        binding.tvMenuTitle.alpha = 0f
        binding.tvMenuTitle.animate()
            .alpha(1f)
            .setDuration(300)
            .setStartDelay(200)
            .start()
        
        // Animar opciones del menú en secuencia
        val cards = listOf(
            binding.cardPortionsPerDay,
            binding.cardMealTimes,
            binding.cardWeeklyLog,
            binding.cardNotifications
        )
        
        cards.forEachIndexed { index, card ->
            card.alpha = 0f
            card.translationX = -100f
            card.animate()
                .alpha(1f)
                .translationX(0f)
                .setDuration(400)
                .setStartDelay((300 + index * 80).toLong())
                .setInterpolator(OvershootInterpolator())
                .start()
        }
    }
    
    private fun animateCardClick(view: View) {
        view.animate()
            .scaleX(0.95f)
            .scaleY(0.95f)
            .setDuration(100)
            .withEndAction {
                view.animate()
                    .scaleX(1f)
                    .scaleY(1f)
                    .setDuration(100)
                    .start()
            }
            .start()
    }
    
    private fun startActivityWithTransition(activityClass: Class<*>) {
        val intent = Intent(this, activityClass)
        startActivity(intent)
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left)
    }
    
    override fun onBackPressed() {
        super.onBackPressed()
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right)
    }
}

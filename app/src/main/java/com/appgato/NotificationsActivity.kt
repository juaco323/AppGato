package com.appgato

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.appgato.databinding.ActivityNotificationsBinding

class NotificationsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityNotificationsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityNotificationsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = getString(R.string.notifications)

        binding.tvNotificationInfo.text = """
            Las notificaciones se enviarán automáticamente en los horarios configurados.
            
            Para configurar los horarios de comida, ve a:
            Menú → Horarios de comida
            
            El mensaje de notificación incluirá el nombre de tu gato y la hora establecida.
        """.trimIndent()
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}

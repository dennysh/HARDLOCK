package com.example.hardlock

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Ocultar la barra de acción si está presente
        supportActionBar?.hide()

        // Configurar botones principales
        findViewById<Button>(R.id.btnContinuar).setOnClickListener {
            startActivity(Intent(this, MainActivity2::class.java))
        }

        findViewById<Button>(R.id.btnIniciarSesion).setOnClickListener {
            // TODO: Implementar navegación a la pantalla de inicio de sesión
        }

        // Configurar botones de redes sociales
        findViewById<ImageButton>(R.id.btnTwitter).setOnClickListener {
            abrirRedSocial("https://twitter.com/tuempresa")
        }

        findViewById<ImageButton>(R.id.btnLinkedin).setOnClickListener {
            abrirRedSocial("https://linkedin.com/company/tuempresa")
        }

        findViewById<ImageButton>(R.id.btnGithub).setOnClickListener {
            abrirRedSocial("https://github.com/tuempresa")
        }
    }

    private fun abrirRedSocial(url: String) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        startActivity(intent)
    }
}
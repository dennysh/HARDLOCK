package com.example.hardlock

import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.VideoView
import androidx.appcompat.app.AppCompatActivity

class MainActivity2 : AppCompatActivity() {
    
    // Variables para los componentes de la UI
    private lateinit var videoView: VideoView
    private lateinit var btnPlayVideo: Button
    private lateinit var btnContinuar: Button
    private lateinit var overlay: View
    
    // Variables para controlar el estado del video
    private var isVideoPlaying = false
    private var videoPosition = 0
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main2)

        // Ocultar la barra de acción si está presente
        supportActionBar?.hide()
        
        // Inicializar componentes de la UI
        initializeViews()
        
        // Configurar VideoView
        setupVideoView()
        
        // Configurar botones
        setupButtons()
    }
    
    /**
     * Inicializa todas las vistas de la interfaz de usuario
     */
    private fun initializeViews() {
        videoView = findViewById(R.id.videoView)
        btnPlayVideo = findViewById(R.id.btnPlayVideo)
        btnContinuar = findViewById(R.id.btnContinuar)
        overlay = findViewById(R.id.overlay)
    }
    
    /**
     * Configura el VideoView con el video local
     */
    private fun setupVideoView() {
        try {
            // Obtener la ruta del video desde la carpeta raw
            val videoPath = "android.resource://" + packageName + "/" + R.raw.video
            
            // Configurar la URI del video
            val videoUri = Uri.parse(videoPath)
            videoView.setVideoURI(videoUri)
            
            // Configurar el listener para cuando el video termine
            videoView.setOnCompletionListener {
                onVideoCompleted()
            }
            
            // Configurar el listener para cuando el video esté listo
            videoView.setOnPreparedListener { mediaPlayer ->
                // Configurar el video para que se ajuste al tamaño del VideoView
                mediaPlayer.isLooping = false
                mediaPlayer.setVideoScalingMode(android.media.MediaPlayer.VIDEO_SCALING_MODE_SCALE_TO_FIT_WITH_CROPPING)
            }
            
        } catch (e: Exception) {
            // Manejar errores de carga del video
            e.printStackTrace()
            btnPlayVideo.text = "Error al cargar video"
            btnPlayVideo.isEnabled = false
        }
    }
    
    /**
     * Configura los botones y sus listeners
     */
    private fun setupButtons() {
        // Botón para reproducir/pausar video
        btnPlayVideo.setOnClickListener {
            if (isVideoPlaying) {
                pauseVideo()
            } else {
                playVideo()
            }
        }
        
        // Botón para continuar
        btnContinuar.setOnClickListener {
            // TODO: Implementar navegación a la siguiente pantalla
            // Por ahora solo pausamos el video si está reproduciéndose
            if (isVideoPlaying) {
                pauseVideo()
            }
        }
    }
    
    /**
     * Inicia la reproducción del video
     */
    private fun playVideo() {
        try {
            // Mostrar el VideoView y el overlay
            videoView.visibility = View.VISIBLE
            overlay.visibility = View.VISIBLE
            
            // Ocultar los elementos de la UI
            hideUIElements()
            
            // Reproducir el video
            videoView.start()
            isVideoPlaying = true
            
            // Cambiar el texto del botón
            btnPlayVideo.text = "Pausar Video"
            
        } catch (e: Exception) {
            e.printStackTrace()
            btnPlayVideo.text = "Error al reproducir"
        }
    }
    
    /**
     * Pausa la reproducción del video
     */
    private fun pauseVideo() {
        try {
            // Guardar la posición actual del video
            videoPosition = videoView.currentPosition
            
            // Pausar el video
            videoView.pause()
            isVideoPlaying = false
            
            // Ocultar el VideoView y el overlay
            videoView.visibility = View.INVISIBLE
            overlay.visibility = View.INVISIBLE
            
            // Mostrar los elementos de la UI
            showUIElements()
            
            // Cambiar el texto del botón
            btnPlayVideo.text = "Ver Video"
            
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
    
    /**
     * Maneja el evento cuando el video termina de reproducirse
     */
    private fun onVideoCompleted() {
        isVideoPlaying = false
        videoPosition = 0
        
        // Ocultar el VideoView y el overlay
        videoView.visibility = View.INVISIBLE
        overlay.visibility = View.INVISIBLE
        
        // Mostrar los elementos de la UI
        showUIElements()
        
        // Cambiar el texto del botón
        btnPlayVideo.text = "Ver Video"
    }
    
    /**
     * Oculta los elementos de la UI durante la reproducción del video
     */
    private fun hideUIElements() {
        findViewById<View>(R.id.logoHardlock).visibility = View.INVISIBLE
        findViewById<View>(R.id.welcomeText).visibility = View.INVISIBLE
        findViewById<View>(R.id.descriptionText).visibility = View.INVISIBLE
        btnContinuar.visibility = View.INVISIBLE
    }
    
    /**
     * Muestra los elementos de la UI después de la reproducción del video
     */
    private fun showUIElements() {
        findViewById<View>(R.id.logoHardlock).visibility = View.VISIBLE
        findViewById<View>(R.id.welcomeText).visibility = View.VISIBLE
        findViewById<View>(R.id.descriptionText).visibility = View.VISIBLE
        btnContinuar.visibility = View.VISIBLE
    }
    
    /**
     * Maneja el ciclo de vida de la actividad para pausar el video cuando la app está en segundo plano
     */
    override fun onPause() {
        super.onPause()
        if (isVideoPlaying) {
            pauseVideo()
        }
    }
    
    /**
     * Restaura el estado del video cuando la actividad se reanuda
     */
    override fun onResume() {
        super.onResume()
        if (videoPosition > 0 && !isVideoPlaying) {
            videoView.seekTo(videoPosition)
        }
    }
}
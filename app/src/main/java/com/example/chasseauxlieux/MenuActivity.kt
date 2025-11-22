package com.example.chasseauxlieux

import android.content.Intent
import android.graphics.SurfaceTexture
import android.media.MediaPlayer
import android.net.Uri
import android.os.Bundle
import android.view.Surface
import android.view.TextureView
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MenuActivity : AppCompatActivity() {

    private var videoPlayer: MediaPlayer? = null
    private lateinit var textureView: TextureView

    // NOUVEAU DRAPEAU
    private var vaAuJeu = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_menu)

        // --- Gestion Vidéo Menu (inchangée) ---
        textureView = findViewById(R.id.vidBgMenu)
        textureView.surfaceTextureListener = object : TextureView.SurfaceTextureListener {
            override fun onSurfaceTextureAvailable(surface: SurfaceTexture, width: Int, height: Int) {
                val videoPath = "android.resource://${packageName}/${R.raw.vid_bg_menu}"
                val uri = Uri.parse(videoPath)
                videoPlayer = MediaPlayer().apply {
                    setDataSource(this@MenuActivity, uri)
                    setSurface(Surface(surface))
                    isLooping = true
                    setOnPreparedListener { it.start() }
                    prepareAsync()
                }
            }
            override fun onSurfaceTextureSizeChanged(s: SurfaceTexture, w: Int, h: Int) {}
            override fun onSurfaceTextureDestroyed(s: SurfaceTexture): Boolean {
                videoPlayer?.release()
                videoPlayer = null
                return true
            }
            override fun onSurfaceTextureUpdated(s: SurfaceTexture) {}
        }

        // --- Boutons ---
        val btnPlay = findViewById<Button>(R.id.btnPlay)

        btnPlay.setOnClickListener {
            // IMPORTANT : On signale qu'on va au jeu -> PAS de coupure son
            vaAuJeu = true
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }

        // Autres boutons (Rules, Credits...) - Pas besoin de changer vaAuJeu pour eux
        findViewById<Button>(R.id.btnRules).setOnClickListener { startActivity(Intent(this, RulesActivity::class.java)) }
        findViewById<Button>(R.id.btnCredits).setOnClickListener { startActivity(Intent(this, CreditsActivity::class.java)) }
        findViewById<Button>(R.id.btnSauvegarde).setOnClickListener { startActivity(Intent(this, SauvegardeActivity::class.java)) }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    override fun onPause() {
        super.onPause()
        // 1. La vidéo du menu DOIT s'arrêter (car on change d'écran)
        videoPlayer?.let { if (it.isPlaying) it.pause() }

        // 2. La musique (Tinkerbell) NE DOIT PAS s'arrêter SI on va au jeu
        if (!vaAuJeu) {
            VideoActivity.musicPlayer?.pause()
        }
    }

    override fun onResume() {
        super.onResume()
        vaAuJeu = false // On remet à zéro

        // On relance tout
        videoPlayer?.start()
        VideoActivity.musicPlayer?.start()
    }

    override fun onDestroy() {
        super.onDestroy()
        videoPlayer?.release()
    }
}
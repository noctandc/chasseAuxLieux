package com.example.chasseauxlieux

import android.content.Intent
import android.graphics.SurfaceTexture
import android.media.MediaPlayer
import android.net.Uri
import android.os.Bundle
import android.view.Surface
import android.view.TextureView
import androidx.appcompat.app.AppCompatActivity

class VideoActivity : AppCompatActivity() {

    // Variable PARTAGÉE (accessible partout)
    companion object {
        var musicPlayer: MediaPlayer? = null
    }

    private lateinit var mediaPlayerVideo: MediaPlayer
    private lateinit var textureView: TextureView
    private var vaAuMenu = false // Drapeau de sécurité

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        textureView = TextureView(this)
        setContentView(textureView)

        // 1. On lance la musique TINKERBELL (si pas déjà lancée)
        if (musicPlayer == null) {
            musicPlayer = MediaPlayer.create(applicationContext, R.raw.tinkerbell)
            musicPlayer?.isLooping = true
        }
        musicPlayer?.start()

        // 2. Gestion de la vidéo d'intro
        textureView.surfaceTextureListener = object : TextureView.SurfaceTextureListener {
            override fun onSurfaceTextureAvailable(surface: SurfaceTexture, width: Int, height: Int) {
                val videoPath = "android.resource://" + packageName + "/" + R.raw.vid_bg_menu
                val uri = Uri.parse(videoPath)
                mediaPlayerVideo = MediaPlayer().apply {
                    setDataSource(this@VideoActivity, uri)
                    setSurface(Surface(surface))
                    isLooping = true
                    setOnPreparedListener {
                        start()
                        textureView.postDelayed({
                            // On signale qu'on part au menu -> PAS de coupure son
                            vaAuMenu = true
                            val intent = Intent(this@VideoActivity, MenuActivity::class.java)
                            startActivity(intent)
                            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
                        }, 2000)
                    }
                    prepareAsync()
                }
            }
            override fun onSurfaceTextureSizeChanged(s: SurfaceTexture, w: Int, h: Int) {}
            override fun onSurfaceTextureDestroyed(s: SurfaceTexture) = false
            override fun onSurfaceTextureUpdated(s: SurfaceTexture) {}
        }
    }

    override fun onPause() {
        super.onPause()
        // Si on ne va PAS au menu (donc on quitte l'appli), on coupe le son
        if (!vaAuMenu) {
            musicPlayer?.pause()
        }
        // La vidéo d'intro, elle, on la coupe toujours
        if (this::mediaPlayerVideo.isInitialized && mediaPlayerVideo.isPlaying) {
            mediaPlayerVideo.pause()
        }
    }

    override fun onResume() {
        super.onResume()
        vaAuMenu = false
        if (musicPlayer?.isPlaying == false) musicPlayer?.start()
        if (this::mediaPlayerVideo.isInitialized) mediaPlayerVideo.start()
    }
}
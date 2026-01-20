package com.sortyx.tv

import android.os.Bundle
import android.view.View
import androidx.activity.ComponentActivity
import androidx.camera.view.PreviewView
import com.google.android.exoplayer2.ui.PlayerView
import com.google.firebase.database.*

class MainActivity : ComponentActivity() {

    private lateinit var adPlayer: AdPlayer
    private lateinit var cameraManager: CameraManager

    private val db = FirebaseDatabase.getInstance()
    private val modeRef = db.getReference("devices/SortyxBin1/mode")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.decorView.systemUiVisibility =
            View.SYSTEM_UI_FLAG_FULLSCREEN or View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY

        setContentView(R.layout.activity_main)

        val adView = findViewById<PlayerView>(R.id.adPlayerView)
        val cameraView = findViewById<PreviewView>(R.id.cameraPreview)

        adPlayer = AdPlayer(this, adView)
        cameraManager = CameraManager(this, cameraView)

        listenMode(adView, cameraView)
    }

    private fun listenMode(adView: View, cameraView: View) {
        modeRef.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                when (snapshot.getValue(Int::class.java) ?: 0) {

                    0 -> { // AD MODE
                        cameraManager.stop()
                        cameraView.visibility = View.GONE
                        adView.visibility = View.VISIBLE
                        adPlayer.playAd(
                            "https://res.cloudinary.com/demo/video/upload/sample.mp4"
                        )
                    }

                    1 -> { // CAMERA MODE
                        adPlayer.stop()
                        adView.visibility = View.GONE
                        cameraView.visibility = View.VISIBLE
                        cameraManager.start()
                    }
                }
            }

            override fun onCancelled(error: DatabaseError) {}
        })
    }
}

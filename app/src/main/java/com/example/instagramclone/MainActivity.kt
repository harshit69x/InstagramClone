package com.example.instagramclone

import android.media.MediaPlayer
import android.media.MediaPlayer.OnPreparedListener
import android.net.Uri
import android.os.Bundle
import android.widget.VideoView
import androidx.appcompat.app.AppCompatActivity


class MainActivity : AppCompatActivity() {
    var videoView: VideoView? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        videoView = findViewById<VideoView?>(R.id.videoView)

        val uri = Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.reel2)
        videoView!!.setVideoURI(uri)

        videoView!!.setOnPreparedListener(OnPreparedListener { mp: MediaPlayer? ->
            mp!!.setLooping(true)
            val videoRatio = mp.getVideoWidth().toFloat() / mp.getVideoHeight()
            val screenRatio = videoView!!.getWidth().toFloat() / videoView!!.getHeight()

            val scale: Float

            if (videoRatio > screenRatio) {
                scale = videoView!!.getHeight() / mp.getVideoHeight().toFloat()
            } else {
                scale = videoView!!.getWidth() / mp.getVideoWidth().toFloat()
            }

            videoView!!.setScaleX(scale)
            videoView!!.setScaleY(scale)
        })
        videoView!!.start()
    }

    override fun onResume() {
        super.onResume()
        videoView!!.start() // resume when app returns
    }

    override fun onPause() {
        super.onPause()
        videoView!!.pause() // pause when app minimized
    }
}
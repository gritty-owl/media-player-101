package com.owl.mediaplayer101

import android.net.Uri
import android.os.Bundle
import android.widget.MediaController
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.owl.mediaplayer101.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Use ViewBinding to inflate the layout
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Apply window insets for edge-to-edge support
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // 1. Get the VideoView from the binding
        val videoView = binding.testView

        // 2. Create and set up the MediaController (play/pause buttons)
        val mediaController = MediaController(this)
        mediaController.setAnchorView(videoView)
        videoView.setMediaController(mediaController)

        // 3. Specify the location of the video file
        // Ensure the file in res/raw is named "mrbean.mp4" (no hyphens)
        val uri: Uri = Uri.parse("android.resource://$packageName/${R.raw.mrbean}")

        // 4. Set the URI and start the video
        videoView.setVideoURI(uri)
        videoView.requestFocus()
        videoView.start()
    }
}

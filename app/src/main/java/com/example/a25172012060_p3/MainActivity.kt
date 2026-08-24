package com.example.a25172012060_p3

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.AlarmClock
import android.provider.CallLog
import android.provider.MediaStore
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())

            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )

            insets
        }

        implicitIntent()
        explicitIntent()
    }

    private fun implicitIntent() {

        // Open URL
        findViewById<Button>(R.id.browseBtn).setOnClickListener {

            val url = findViewById<EditText>(R.id.browseET)
                .text
                .toString()

            val intent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse(url)
            )

            startActivity(intent)
        }

        // Open Dialer
        findViewById<Button>(R.id.callBtn).setOnClickListener {

            val number = findViewById<EditText>(R.id.callET)
                .text
                .toString()

            val intent = Intent(
                Intent.ACTION_DIAL,
                Uri.parse("tel:$number")
            )

            startActivity(intent)
        }

        // Open Call Log
        findViewById<Button>(R.id.callLogBtn).setOnClickListener {

            val intent = Intent(Intent.ACTION_VIEW)
            intent.type = CallLog.Calls.CONTENT_TYPE

            startActivity(intent)
        }

        // Open Gallery
        findViewById<Button>(R.id.galleryBtn).setOnClickListener {

            val intent = Intent(
                Intent.ACTION_PICK,
                MediaStore.Images.Media.EXTERNAL_CONTENT_URI
            )

            startActivity(intent)
        }

        // Open Camera
        findViewById<Button>(R.id.camBtn).setOnClickListener {

            val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)

            startActivity(intent)
        }

        // Open Alarm App
        findViewById<Button>(R.id.almBtn).setOnClickListener {

            val intent = Intent(AlarmClock.ACTION_SHOW_ALARMS)

            startActivity(intent)
        }
    }

    private fun explicitIntent() {

        // Open Login Activity
        findViewById<Button>(R.id.loginBtn).setOnClickListener {

            val intent = Intent(
                this@MainActivity,
                LoginActivity::class.java
            )

            startActivity(intent)
        }
    }
}
package com.example.mad_5

import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {

    private lateinit var imageView: ImageView
    private var rotationAngle = 0f

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        imageView = findViewById(R.id.imageView)
        val btnUpload: Button = findViewById(R.id.btnUpload)

        // Setup Image Picker
        val getImage = registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
            uri?.let {
                imageView.setImageURI(it)
                Toast.makeText(this, "Image Uploaded!", Toast.LENGTH_SHORT).show()
            }
        }

        btnUpload.setOnClickListener {
            getImage.launch("image/*")
        }

        // Long Press to Rotate
        imageView.setOnLongClickListener {
            rotationAngle += 90f
            imageView.rotation = rotationAngle
            Toast.makeText(this, "Rotated to $rotationAngle°", Toast.LENGTH_SHORT).show()
            true
        }
    }
}
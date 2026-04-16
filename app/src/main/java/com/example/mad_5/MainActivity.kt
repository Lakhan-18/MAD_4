package com.example.mad_5

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.GestureDetector
import android.view.MotionEvent
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GestureDetectorCompat
import kotlin.random.Random

class MainActivity : AppCompatActivity(),
    GestureDetector.OnGestureListener,
    GestureDetector.OnDoubleTapListener {

    private lateinit var mDetector: GestureDetectorCompat
    private lateinit var gestureArea: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnClick: Button = findViewById(R.id.btnClick)
        val btnLongPress: Button = findViewById(R.id.btnLongPress)
        gestureArea = findViewById(R.id.gestureArea)

        mDetector = GestureDetectorCompat(this, this)
        mDetector.setOnDoubleTapListener(this)

        // TASK: Single Click to Redirect to Second Page
        btnClick.setOnClickListener {
            val intent = Intent(this, SecondActivity::class.java)
            startActivity(intent)
            Toast.makeText(this, "Opening Image Page...", Toast.LENGTH_SHORT).show()
        }

        // TASK: Long Press on Button
        btnLongPress.setOnLongClickListener {
            Toast.makeText(this, "Button Long Pressed!", Toast.LENGTH_SHORT).show()
            true
        }

        // Pass touches to GestureDetector
        gestureArea.setOnTouchListener { v, event ->
            if (mDetector.onTouchEvent(event)) {
                true
            } else {
                if (event.action == MotionEvent.ACTION_UP) {
                    v.performClick()
                }
                true
            }
        }
    }

    // GESTURE METHODS
    override fun onFling(e1: MotionEvent?, e2: MotionEvent, vX: Float, vY: Float): Boolean {
        val randomColor = Color.rgb(Random.nextInt(256), Random.nextInt(256), Random.nextInt(256))
        gestureArea.setBackgroundColor(randomColor)
        return true
    }

    override fun onDoubleTap(e: MotionEvent): Boolean {
        gestureArea.text = "Double Tap!"
        return true
    }

    override fun onSingleTapConfirmed(e: MotionEvent): Boolean {
        gestureArea.text = "Single Tap Confirmed"
        return true
    }

    override fun onLongPress(e: MotionEvent) {
        gestureArea.text = "Area Long Pressed"
    }

    override fun onDown(e: MotionEvent): Boolean = true
    override fun onShowPress(e: MotionEvent) {}
    override fun onSingleTapUp(e: MotionEvent): Boolean = false
    override fun onScroll(e1: MotionEvent?, e2: MotionEvent, dX: Float, dY: Float): Boolean = false
    override fun onDoubleTapEvent(e: MotionEvent): Boolean = false
}
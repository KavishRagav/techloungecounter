package com.example.techloungecounter

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    private var studentCount = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val txtCount = findViewById<TextView>(R.id.txtCount)
        val btnCheckIn = findViewById<Button>(R.id.btnCheckIn)
        val btnCheckOut = findViewById<Button>(R.id.btnCheckOut)

        btnCheckIn.setOnClickListener {

            studentCount++
            txtCount.text = "Students Inside: $studentCount"

        }

        btnCheckOut.setOnClickListener {

            if (studentCount > 0) {
                studentCount--
            }

            txtCount.text = "Students Inside: $studentCount"

        }
    }
}
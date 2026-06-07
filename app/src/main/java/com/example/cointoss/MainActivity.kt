package com.example.cointoss

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.Random

class MainActivity : AppCompatActivity() {

    private var headsCount = 0
    private var tailsCount = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val resultTextView = findViewById<TextView>(R.id.resultTextView)
        val statsTextView = findViewById<TextView>(R.id.statsTextView)
        val flipButton = findViewById<Button>(R.id.flipButton)

        val random = Random()

        flipButton.setOnClickListener {
            val isHeads = random.nextBoolean()

            if (isHeads) {
                headsCount++
                resultTextView.text = "Heads! 🪙"
            } else {
                tailsCount++
                resultTextView.text = "Tails! 🪙"
            }

            statsTextView.text = "Heads: $headsCount | Tails: $tailsCount"
        }
    }
}

package com.example.pianokeyboad

import android.media.MediaPlayer
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // Map QWERTY buttons to piano notes (you can expand this mapping)
    private val keyNoteMap = mapOf(
        "Q" to R.raw.c,
        "W" to R.raw.d,
        "E" to R.raw.e,
        "R" to R.raw.f,
        "T" to R.raw.g,
        "Y" to R.raw.a,
        "U" to R.raw.b,
        "I" to R.raw.c_high,
        "O" to R.raw.d_high,
        "P" to R.raw.e_high,
        // Second row
        "A" to R.raw.f_high,
        "S" to R.raw.g_high,
        "D" to R.raw.a_high,
        "F" to R.raw.b_high,
        "G" to R.raw.c,
        "H" to R.raw.d,
        "J" to R.raw.e,
        "K" to R.raw.f,
        "L" to R.raw.g,
        // Third row
        "Z" to R.raw.a,
        "X" to R.raw.b,
        "C" to R.raw.c_high,
        "V" to R.raw.d_high,
        "B" to R.raw.e_high,
        "N" to R.raw.f_high,
        "M" to R.raw.g_high
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val keys = listOf(
            "Q","W","E","R","T","Y","U","I","O","P",
            "A","S","D","F","G","H","J","K","L",
            "Z","X","C","V","B","N","M"
        )

        keys.forEach { key ->
            val btnId = resources.getIdentifier("btn_${key.lowercase()}", "id", packageName)
            val button = findViewById<Button>(btnId)
            button.setOnClickListener {
                keyNoteMap[key]?.let { resId ->
                    val player = MediaPlayer.create(this, resId)
                    player.setOnCompletionListener { it.release() }
                    player.start()
                }
            }
        }
    }
}
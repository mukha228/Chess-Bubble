package com.chessbubble

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(30, 50, 30, 30)

        val title = TextView(this)
        title.text = "♟ CHESS BUBBLE"
        title.textSize = 28f
        layout.addView(title)

        val info = TextView(this)
        info.text = "Выбери уровень игры:"
        info.textSize = 20f
        layout.addView(info)

        val levels = listOf(
            "500–1500 ELO",
            "1500–2000 ELO",
            "2000–2500 ELO",
            "2500–3000 ELO"
        )

        levels.forEach { level ->
            val button = Button(this)
            button.text = level
            layout.addView(button)
        }

        val note = TextView(this)
        note.text = "Режим тренировки и анализа партий"
        layout.addView(note)

        setContentView(layout)
    }
}

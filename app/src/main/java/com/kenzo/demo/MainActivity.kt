
package com.kenzo.demo

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 35, 24, 24)
            setBackgroundColor(Color.rgb(15, 15, 22))
        }

        val title = TextView(this).apply {
            text = "KENZO MENU"
            textSize = 28f
            setTextColor(Color.rgb(170, 100, 255))
            gravity = Gravity.CENTER
        }
        layout.addView(title)

        val subtitle = TextView(this).apply {
            text = "ANDROID DEMO • VERSION 1.0"
            textSize = 12f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }
        layout.addView(subtitle)

        fun addSwitch(label: String) {
            val item = Switch(this).apply {
                text = label
                textSize = 16f
                setTextColor(Color.WHITE)
                setPadding(8, 18, 8, 18)
            }
            layout.addView(item)
        }

        addSwitch("Aimbot Demo")
        addSwitch("ESP Demo")
        addSwitch("No Recoil Demo")
        addSwitch("Visual Effects")
        addSwitch("Floating Menu")

        val info = TextView(this).apply {
            text = "KENZO — тестовое меню. Переключатели демонстрационные."
            textSize = 13f
            setTextColor(Color.LTGRAY)
            setPadding(0, 30, 0, 0)
        }
        layout.addView(info)

        setContentView(layout)
    }
}

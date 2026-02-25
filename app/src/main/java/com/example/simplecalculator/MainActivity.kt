package com.example.simplecalculator

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.GridLayout
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    private lateinit var display: TextView

    private var current = ""
    private var operator = ""
    private var firstNumber = 0.0

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        display = findViewById(R.id.display)
        val grid = findViewById<GridLayout>(R.id.grid)

        for (i in 0 until grid.childCount) {

            val button = grid.getChildAt(i) as Button

            button.setOnClickListener {

                val text = button.text.toString()

                when (text) {

                    "C" -> {
                        current = ""
                        operator = ""
                        firstNumber = 0.0
                        display.text = "0"
                    }

                    "+", "-", "*", "/" -> {
                        operator = text
                        firstNumber = current.toDouble()
                        current = ""
                    }

                    "=" -> {

                        val secondNumber = current.toDouble()

                        val result = when (operator) {
                            "+" -> firstNumber + secondNumber
                            "-" -> firstNumber - secondNumber
                            "*" -> firstNumber * secondNumber
                            "/" -> firstNumber / secondNumber
                            else -> secondNumber
                        }

                        display.text = result.toString()
                        current = result.toString()
                    }

                    else -> {
                        current += text
                        display.text = current
                    }
                }
            }
        }
    }
}

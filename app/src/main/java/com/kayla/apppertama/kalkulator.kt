package com.kayla.apppertama

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class kalkulator : AppCompatActivity() {

    private lateinit var tvHint: TextView
    private lateinit var tvResult: TextView

    private var currentInput = ""
    private var operator = ""
    private var firstValue = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_kalkulator)

        tvHint = findViewById(R.id.tvhint)
        tvResult = findViewById(R.id.tvresult)

        setNumberButtonListeners()
        setOperatorButtonListeners()

        findViewById<Button>(R.id.btnac).setOnClickListener { clearAll() }
        findViewById<Button>(R.id.btnBlackspace).setOnClickListener { deleteLast() }
        findViewById<Button>(R.id.btnHasil).setOnClickListener { calculate() }
        findViewById<Button>(R.id.btnkoma).setOnClickListener { addComma() }
    }

    private fun setNumberButtonListeners() {
        val numberButtons = listOf(
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
            R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9
        )

        for (id in numberButtons) {
            findViewById<Button>(id).setOnClickListener {
                val num = (it as Button).text.toString()
                currentInput += num
                tvHint.text = currentInput
            }
        }
    }

    private fun setOperatorButtonListeners() {
        val operators = mapOf(
            R.id.btnplus to "+",
            R.id.btnmin to "-",
            R.id.btnKali to "x",
            R.id.btnBagi to "÷",
            R.id.btnPersen to "%"
        )

        for ((id, symbol) in operators) {
            findViewById<Button>(id).setOnClickListener {
                if (currentInput.isNotEmpty()) {
                    firstValue = currentInput
                    currentInput = ""
                    operator = symbol
                    tvHint.text = "$firstValue $operator "
                }
            }
        }
    }

    private fun addComma() {
        if (!currentInput.contains(",")) {
            currentInput += ","
            tvHint.text = currentInput
        }
    }

    private fun calculate() {
        if (firstValue.isEmpty() || currentInput.isEmpty()) return

        val a = firstValue.replace(",", ".").toDouble()
        val b = currentInput.replace(",", ".").toDouble()

        val result = when (operator) {
            "+" -> a + b
            "-" -> a - b
            "x" -> a * b
            "÷" -> if (b != 0.0) a / b else Double.NaN
            "%" -> a * (b / 100)
            else -> 0.0
        }
        val finalresult = if (result% 1.0 == 0.0){
            result.toInt().toString()
        }else{
            result.toString().replace(".",",")
        }

        tvResult.text = finalresult
    }

    private fun clearAll() {
        currentInput = ""
        firstValue = ""
        operator = ""
        tvHint.text = "0"
        tvResult.text = "0"
    }

    private fun deleteLast() {
        if (currentInput.isNotEmpty()) {
            currentInput = currentInput.dropLast(1)
            tvHint.text = if (currentInput.isEmpty()) "0" else currentInput
        }
    }
}

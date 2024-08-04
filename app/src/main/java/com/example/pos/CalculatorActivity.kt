package com.example.pos

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class CalculatorActivity : AppCompatActivity() {

    private lateinit var editText: EditText
    private lateinit var textViewResult: TextView

    private var valueOne = 0f
    private var valueTwo = 0f
    private var currentOperation = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.calculator)

        editText = findViewById(R.id.textView)
        textViewResult = findViewById(R.id.textView1)

        val buttonAdd: Button = findViewById(R.id.add)
        val buttonSubtract: Button = findViewById(R.id.subtract)
        val buttonMultiply: Button = findViewById(R.id.multiply)
        val buttonDivide: Button = findViewById(R.id.divide)
        val buttonEquals: Button = findViewById(R.id.equals)
        val buttonClear: Button = findViewById(R.id.clearbutton)
        val buttonBackspace: Button = findViewById(R.id.delete)

        val numberButtons = arrayOf(
            findViewById<Button>(R.id.zero),
            findViewById<Button>(R.id.one),
            findViewById<Button>(R.id.two),
            findViewById<Button>(R.id.three),
            findViewById<Button>(R.id.four),
            findViewById<Button>(R.id.five),
            findViewById<Button>(R.id.six),
            findViewById<Button>(R.id.seven),
            findViewById<Button>(R.id.eight),
            findViewById<Button>(R.id.nine)
        )

        val numberClickListener = View.OnClickListener { v ->
            val button = v as Button
            val number = button.text.toString()
            editText.append(number)
        }

        numberButtons.forEach { it.setOnClickListener(numberClickListener) }

        val operatorClickListener = View.OnClickListener { v ->
            val input = editText.text.toString()
            if (input.isNotEmpty()) {
                valueOne = input.toFloat()
                val button = v as Button
                currentOperation = button.text.toString()
                editText.setText("")
            }
        }

        buttonAdd.setOnClickListener(operatorClickListener)
        buttonSubtract.setOnClickListener(operatorClickListener)
        buttonMultiply.setOnClickListener(operatorClickListener)
        buttonDivide.setOnClickListener(operatorClickListener)

        buttonEquals.setOnClickListener {
            val input = editText.text.toString()
            if (input.isNotEmpty() && currentOperation.isNotEmpty()) {
                valueTwo = input.toFloat()
                val result = when (currentOperation) {
                    "+" -> valueOne + valueTwo
                    "-" -> valueOne - valueTwo
                    "*" -> valueOne * valueTwo
                    "➗" -> {
                        if (valueTwo != 0f) {
                            valueOne / valueTwo
                        } else {
                            textViewResult.text = "Error: Division by zero"
                            return@setOnClickListener
                        }
                    }
                    else -> 0f
                }
                textViewResult.text = result.toString()
                editText.setText("")
                currentOperation = ""
            }
        }

        buttonClear.setOnClickListener {
            editText.setText("")
            textViewResult.text = ""
            currentOperation = ""
        }

        buttonBackspace.setOnClickListener {
            val currentText = editText.text.toString()
            if (currentText.isNotEmpty()) {
                editText.setText(currentText.substring(0, currentText.length - 1))
                editText.setSelection(editText.text.length)
            }
        }
    }
}

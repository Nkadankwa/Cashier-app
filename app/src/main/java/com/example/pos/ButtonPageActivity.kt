package com.example.pos

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity

class ButtonPageActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.buttonpage)

        val btnCalc = findViewById<View>(R.id.btn_calc)
        val btnCasher = findViewById<View>(R.id.btn_casher)
        val btnDatabase = findViewById<View>(R.id.btnDatabase)


        btnCalc?.setOnClickListener {
            startActivity(
                Intent(
                    this@ButtonPageActivity,
                    CalculatorActivity::class.java
                )
            )
        }

        btnCasher?.setOnClickListener {
            startActivity(
                Intent(
                    this@ButtonPageActivity,
                    CasherLoginActivity::class.java
                )
            )
        }
        btnDatabase?.setOnClickListener {
            startActivity(
                Intent(
                    this@ButtonPageActivity,
                    DatabaseActivity::class.java
                )
            )
        }

    }
}

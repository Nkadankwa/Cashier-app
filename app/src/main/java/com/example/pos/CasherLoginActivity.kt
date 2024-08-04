package com.example.pos

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.pos.Casher.Activity.GlobalObject
import com.example.pos.Casher.BLL.LoginBLL
import com.example.pos.Casher.utils.DBHelper

class CasherLoginActivity : AppCompatActivity() {
    private lateinit var jetImage: ImageView
    private lateinit var btnOk: Button
    private lateinit var btnCancel: Button
    private lateinit var usercodeSource: EditText
    private lateinit var passwordSource: EditText
    private lateinit var dbHelper: DBHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.casherlogin)
        dbHelper = DBHelper(this)

        jetImage = findViewById<ImageView>(R.id.jetImage)
        btnOk = findViewById<Button>(R.id.btn_login)
        btnCancel = findViewById<Button>(R.id.btn_cancel)
        usercodeSource = findViewById<EditText>(R.id.usercode_Source)
        passwordSource = findViewById<EditText>(R.id.password_Source)

        // Set image from drawable
        jetImage.setImageResource(R.drawable.yaser)

        btnOk.setOnClickListener(View.OnClickListener { onBtnLoginButtonClick() })

        btnCancel.setOnClickListener(View.OnClickListener { finish() })
    }

    override fun onDestroy() {
        dbHelper!!.close()
        super.onDestroy()
    }

    private fun onBtnLoginButtonClick() {
        val usercode = usercodeSource!!.text.toString()
        val password = passwordSource!!.text.toString()

        val loginBLL = LoginBLL(dbHelper)
        val loginCasher = loginBLL.login(usercode, password)
        if (loginCasher != null) {
            GlobalObject.currentcasher = loginCasher

            val intent = Intent(this@CasherLoginActivity, CashPageActivity::class.java)
            startActivity(intent)
        } else {
            Toast.makeText(this, "Error", Toast.LENGTH_SHORT).show()
        }
    }
}

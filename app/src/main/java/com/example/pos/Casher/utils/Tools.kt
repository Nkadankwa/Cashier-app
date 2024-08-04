package com.example.pos.Casher.utils

import android.app.AlertDialog
import android.content.Context
import android.widget.EditText
import android.widget.TextView
import java.util.Date

class Tools {
    var casherName: String? = null
    var casherID: Int = 0
    private val casherPwd: EditText? = null
    fun casher(name: String?, id: Int, pwd: EditText?) {
        var name = name
        var id = id
        var pwd = pwd
        name = this.casherName
        id = this.casherID
        pwd = this.casherPwd
    }

    fun cashMachineInfo(name: String?, machineID: Int, machineCode: String?) {
        // Implement this method if needed
    }

    fun productInfo(name: String?, id: Int) {
        // Implement this method if needed
    }

    fun saleInfo(name: String?, id: Int) {
        salesCounter++
    }

    fun saleDetailInfo(name: String?, id: Int) {
        // Implement this method if needed
    }

    companion object {
        var salesCounter: Int = 0

        fun showAlert(context: Context?, title: String?, message: String?) {
            val builder = AlertDialog.Builder(context)
            builder.setTitle(title)
                .setMessage(message)
                .setPositiveButton("OK", null)
                .show()
        }

        fun setTime(labelTime: TextView) {
            labelTime.text = Date().toString()
        }
    }
}

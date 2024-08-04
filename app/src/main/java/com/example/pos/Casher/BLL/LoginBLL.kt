package com.example.pos.Casher.BLL

import android.annotation.SuppressLint
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.util.Log
import com.example.pos.Casher.Beans.Db_casher
import com.example.pos.Casher.utils.DBHelper

class LoginBLL(dbHelper: DBHelper?) {
    private val dbHelper: DBHelper

    init {
        requireNotNull(dbHelper) { "DBHelper must not be null" }
        this.dbHelper = dbHelper
    }

    @SuppressLint("Range")
    fun login(usercode: String, password: String): Db_casher? {
        var db: SQLiteDatabase? = null
        var cursor: Cursor? = null
        var result: Db_casher? = null

        try {
            db = dbHelper.readableDatabase
            cursor = db.rawQuery(
                "SELECT * FROM db_casher WHERE Casher_Code = ? AND Casher_PWD = ?",
                arrayOf(usercode, password)
            )

            if (cursor != null && cursor.moveToFirst()) {
                result = Db_casher()
                val codeIndex = cursor.getColumnIndexOrThrow("Casher_Code")
                val pwdIndex = cursor.getColumnIndexOrThrow("Casher_PWD")

                result.casher_Code = cursor.getString(codeIndex)
                result.casher_PWD = cursor.getString(pwdIndex)
                // Set other fields if needed
            } else {
                Log.d("LoginBLL", "No matching user found")
            }
        } catch (e: Exception) {
            Log.e("LoginBLL", "Error during login", e)
        } finally {
            cursor?.close()
            db?.close()
        }
        return result
    }
}

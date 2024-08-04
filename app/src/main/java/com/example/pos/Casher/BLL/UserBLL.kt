package com.example.pos.Casher.BLL

import android.annotation.SuppressLint
import android.content.Context
import android.database.Cursor
import com.example.pos.Casher.Beans.Db_casher
import com.example.pos.Casher.utils.DBHelper

class UserBLL(private val context: Context) {
    private val dbHelper = DBHelper(context)

    val allUsers: ArrayList<Db_casher>
        get() {
            val users = ArrayList<Db_casher>()
            val db = dbHelper.readableDatabase
            var cursor: Cursor? = null

            try {
                cursor = db.rawQuery("SELECT * FROM db_casher", null)
                if (cursor.moveToFirst()) {
                    do {
                        @SuppressLint("Range") val id = cursor.getInt(cursor.getColumnIndex("id"))
                        @SuppressLint("Range") val name =
                            cursor.getString(cursor.getColumnIndex("name"))
                        @SuppressLint("Range") val code =
                            cursor.getString(cursor.getColumnIndex("code"))

                        // Add more fields as needed
                        val user = Db_casher(code, name, id)
                        users.add(user)
                    } while (cursor.moveToNext())
                }
            } finally {
                cursor?.close()
                db.close()
            }

            return users
        }
}

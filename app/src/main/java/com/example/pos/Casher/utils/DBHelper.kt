package com.example.pos.Casher.utils

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteException
import android.database.sqlite.SQLiteOpenHelper
import android.util.Log
import java.io.BufferedReader
import java.io.IOException
import java.io.InputStreamReader

class DBHelper(private val context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {
    override fun onCreate(db: SQLiteDatabase) {
        try {
            val inputStream = context.assets.open("billingsystem_sqlite.sql")
            val reader = BufferedReader(InputStreamReader(inputStream, "UTF-8"))
            val sql = StringBuilder()
            var line: String?

            while ((reader.readLine().also { line = it }) != null) {
                sql.append(line).append("\n")
            }
            reader.close()

            // Execute the SQL script
            val statements =
                sql.toString().split(";".toRegex()).dropLastWhile { it.isEmpty() }.toTypedArray()
            for (statement in statements) {
                if (!statement.trim { it <= ' ' }.isEmpty()) {
                    db.execSQL(statement.trim { it <= ' ' })
                }
            }
        } catch (e: IOException) {
            Log.e("DBHelper", "Error reading SQL file", e)
        } catch (e: SQLiteException) {
            Log.e("DBHelper", "Error executing SQL script", e)
        }
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        // Handle database upgrade
        // For now, we'll drop and recreate the database
        db.execSQL("DROP TABLE IF EXISTS db_casher")
        db.execSQL("DROP TABLE IF EXISTS db_cashmachineinfo")
        db.execSQL("DROP TABLE IF EXISTS db_discountpriceinfo")
        db.execSQL("DROP TABLE IF EXISTS db_productinfo")
        db.execSQL("DROP TABLE IF EXISTS db_saledetailinfo")
        db.execSQL("DROP TABLE IF EXISTS db_saleinfo")
        onCreate(db)
    }

    companion object {
        private const val DATABASE_NAME = "billing_system.db"
        private const val DATABASE_VERSION = 1
    }
}

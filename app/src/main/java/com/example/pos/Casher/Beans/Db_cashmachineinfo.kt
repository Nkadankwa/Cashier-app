package com.example.pos.Casher.Beans

import android.content.ContentValues
import com.example.pos.Casher.utils.DBHelper

/**
 * db_cashmachineinfo entity class
 * Fri Jul 05 10:24:36 CST 2024 null
 */
class Db_cashmachineinfo {
    // Getters and Setters
    var cashMachineInfo_ID: Int
    var cashMachineInfo_Code: String
    var cashMachineInfo_Status: String

    // Default Constructor
    constructor() {
        // Initialize with default values if needed
        this.cashMachineInfo_ID = 0
        this.cashMachineInfo_Code = ""
        this.cashMachineInfo_Status = ""
    }

    // Parameterized Constructor
    constructor(id: Int, code: String, status: String) {
        this.cashMachineInfo_ID = id
        this.cashMachineInfo_Code = code
        this.cashMachineInfo_Status = status
    }

    // Method to insert data into the database
    fun insert(dbHelper: DBHelper) {
        val db = dbHelper.writableDatabase
        val values = ContentValues()
        values.put("CashMachineInfo_ID", cashMachineInfo_ID)
        values.put("CashMachineInfo_Code", cashMachineInfo_Code)
        values.put("CashMachineInfo_Status", cashMachineInfo_Status)

        val newRowId = db.insert("db_cashmachineinfo", null, values)
        if (newRowId != -1L) {
            println("Successfully inserted row with ID $newRowId")
        } else {
            println("Failed to insert row")
        }
    }
}

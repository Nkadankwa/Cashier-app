package com.example.pos.Casher.BLL

import android.annotation.SuppressLint
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.util.Log
import com.example.pos.Casher.Beans.Db_productinfo
import com.example.pos.Casher.utils.DBHelper

class ProductInfoBLL
    (dbHelper: DBHelper?) {
    private var dbHelper: DBHelper? = dbHelper

    init {
        requireNotNull(dbHelper) { "DBHelper must not be null" }
    }


    @SuppressLint("Range")
    fun getProductInfoByCode(code: String): Db_productinfo? {
        var productinfo: Db_productinfo? = null
        var db: SQLiteDatabase? = null
        var cursor: Cursor? = null

        try {

            // Get readable database
            db = dbHelper?.readableDatabase

            // Execute query using the correct table name
            if (db != null) {
                cursor =
                    db.rawQuery("SELECT * FROM db_productinfo WHERE Product_Code = ?", arrayOf(code))
            }

            // Check if cursor is not null and has data
            if (cursor != null && cursor.moveToFirst()) {
                // Check if column indices are valid
                val codeIndex = cursor.getColumnIndex("Product_Code")
                val nameIndex = cursor.getColumnIndex("Product_Name")
                val priceIndex = cursor.getColumnIndex("Product_NormalPrice")

                if (codeIndex == -1 || nameIndex == -1 || priceIndex == -1) {
                    Log.e(
                        "ProductInfoBLL",
                        "Invalid column indices. Check if columns exist in the table."
                    )
                    return null
                }

                // Extract product information
                val productCode = cursor.getString(codeIndex)
                val productName = cursor.getString(nameIndex)
                val productPrice = cursor.getFloat(priceIndex)

                // Create Db_productinfo object
                productinfo = Db_productinfo()
                productinfo.Product_Code = productCode
                productinfo.Product_Name = productName
                productinfo.Product_NormalPrice = productPrice.toDouble()
            } else {
                Log.e("ProductInfoBLL", "No data found for code: $code")
            }
        } catch (e: Exception) {
            Log.e("ProductInfoBLL", "Error getting product info", e)
        } finally {
            // Ensure cursor and database are closed
            cursor?.close()
            db?.close()
        }
        return productinfo
    }
}

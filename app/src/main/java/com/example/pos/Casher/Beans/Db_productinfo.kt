package com.example.pos.Casher.Beans

import androidx.annotation.NonNull
import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "db_productinfo")
class Db_productinfo {
    @PrimaryKey(autoGenerate = true)
    @NonNull
    @ColumnInfo(name = "Product_ID")
    var Product_ID: Int = 0

    @ColumnInfo(name = "Product_Code")
    var Product_Code: String? = null

    @ColumnInfo(name = "Product_Name")
    var Product_Name: String? = null

    @ColumnInfo(name = "Product_Unit")
    var Product_Unit: String? = null

    @ColumnInfo(name = "Product_Amount")
    var Product_Amount: Double = 0.0

    @ColumnInfo(name = "Product_NormalPrice")
    var Product_NormalPrice: Double = 0.0

    @ColumnInfo(name = "Product_Status")
    var Product_Status: Int = 0

    @ColumnInfo(name = "CasherID")
    var CasherID: Int = 0
}

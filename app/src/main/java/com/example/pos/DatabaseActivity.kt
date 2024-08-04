package com.example.pos

import android.annotation.SuppressLint
import android.content.ContentValues
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.pos.Casher.Beans.Db_productinfo
import com.example.pos.Casher.BLL.ProductInfoBLL
import com.example.pos.Casher.utils.DBHelper
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class DatabaseActivity : AppCompatActivity() {

    private lateinit var productCodeEditText: EditText
    private lateinit var productNameEditText: EditText
    private lateinit var productPriceEditText: EditText
    private lateinit var recyclerView: RecyclerView
    private lateinit var insertButton: Button
    private lateinit var searchButton: Button
    private lateinit var viewAllButton: Button
    private lateinit var deleteButton: Button
    private lateinit var dbHelper: DBHelper
    private lateinit var productInfoBLL: ProductInfoBLL

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_database)

        dbHelper = DBHelper(this)
        productInfoBLL = ProductInfoBLL(dbHelper)

        productCodeEditText = findViewById(R.id.productCodeEditText)
        productNameEditText = findViewById(R.id.productNameEditText)
        productPriceEditText = findViewById(R.id.productPriceEditText)
        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)
        insertButton = findViewById(R.id.insertButton)
        searchButton = findViewById(R.id.searchButton)
        viewAllButton = findViewById(R.id.viewAllButton)
        deleteButton = findViewById(R.id.deleteButton)

        insertButton.setOnClickListener { insertProduct() }
        searchButton.setOnClickListener { searchProduct() }
        viewAllButton.setOnClickListener { viewAllProducts() }
        deleteButton.setOnClickListener { deleteProduct() }
    }

    private fun insertProduct() {
        val productCode = productCodeEditText.text.toString()
        val productName = productNameEditText.text.toString()
        val productPrice = productPriceEditText.text.toString()

        if (productCode.isNotEmpty() && productName.isNotEmpty() && productPrice.isNotEmpty()) {
            val dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_insert_product, null)
            val amountEditText = dialogView.findViewById<EditText>(R.id.amountEditText)
            val casherIdEditText = dialogView.findViewById<EditText>(R.id.casherIdEditText)

            MaterialAlertDialogBuilder(this)
                .setTitle("Enter Additional Info")
                .setView(dialogView)
                .setPositiveButton("Insert") { _, _ ->
                    val amountText = amountEditText.text.toString()
                    val casherIdText = casherIdEditText.text.toString()

                    if (amountText.isNotEmpty() && casherIdText.isNotEmpty()) {
                        try {
                            val product = Db_productinfo()
                            product.Product_Code = productCode
                            product.Product_Name = productName
                            product.Product_NormalPrice = productPrice.toDouble()
                            val amount = amountText.toInt()
                            val casherId = casherIdText

                            val db = dbHelper.writableDatabase

                            val values = ContentValues().apply {
                                put("Product_Code", product.Product_Code)
                                put("Product_Name", product.Product_Name)
                                put("Product_NormalPrice", product.Product_NormalPrice)
                                put("Product_Amount", amount)
                                put("Product_Status", "Active")
                                put("CasherID", casherId)
                            }

                            val newRowId = db.insert("db_productinfo", null, values)
                            db.close()

                            if (newRowId != -1L) {
                                Toast.makeText(this, "Product inserted successfully", Toast.LENGTH_SHORT).show()
                            } else {
                                Toast.makeText(this, "Failed to insert product", Toast.LENGTH_SHORT).show()
                            }

                        } catch (e: Exception) {
                            Toast.makeText(this, "Invalid input data", Toast.LENGTH_SHORT).show()
                        }
                    } else {
                        Toast.makeText(this, "Amount and CasherID are required", Toast.LENGTH_SHORT).show()
                    }
                }
                .setNegativeButton("Cancel", null)
                .show()
        } else {
            Toast.makeText(this, "Please fill all product fields", Toast.LENGTH_SHORT).show()
        }
    }

    private fun searchProduct() {
        val productCode = productCodeEditText.text.toString()

        if (productCode.isNotEmpty()) {
            val product = productInfoBLL.getProductInfoByCode(productCode)

            if (product != null) {
                Toast.makeText(this, "Product Name: ${product.Product_Name}, Price: ${product.Product_NormalPrice}", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Product not found", Toast.LENGTH_SHORT).show()
            }
        } else {
            Toast.makeText(this, "Please enter product code", Toast.LENGTH_SHORT).show()
        }
    }

    private fun viewAllProducts() {
        val products = getAllProducts()
        if (products.isNotEmpty()) {
            val adapter = ProductAdapter(products)
            recyclerView.adapter = adapter
        } else {
            recyclerView.adapter = null
            Toast.makeText(this, "No products found in the database", Toast.LENGTH_SHORT).show()
        }
    }

    private fun deleteProduct() {
        val productCode = productCodeEditText.text.toString()

        if (productCode.isNotEmpty()) {
            val db = dbHelper.writableDatabase
            val selection = "Product_Code LIKE ?"
            val selectionArgs = arrayOf(productCode)
            val deletedRows = db.delete("db_productinfo", selection, selectionArgs)
            db.close()

            if (deletedRows > 0) {
                Toast.makeText(this, "Product deleted successfully", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Product not found", Toast.LENGTH_SHORT).show()
            }
        } else {
            Toast.makeText(this, "Please enter product code to delete", Toast.LENGTH_SHORT).show()
        }
    }

    @SuppressLint("Range")
    private fun getAllProducts(): List<Db_productinfo> {
        val productList = mutableListOf<Db_productinfo>()
        val db = dbHelper.readableDatabase
        val cursor = db.rawQuery("SELECT * FROM db_productinfo", null)

        if (cursor.moveToFirst()) {
            do {
                val product = Db_productinfo()
                product.Product_Code = cursor.getString(cursor.getColumnIndex("Product_Code"))
                product.Product_Name = cursor.getString(cursor.getColumnIndex("Product_Name"))
                product.Product_NormalPrice = cursor.getDouble(cursor.getColumnIndex("Product_NormalPrice"))
                productList.add(product)
            } while (cursor.moveToNext())
        }

        cursor.close()
        db.close()
        return productList
    }
}

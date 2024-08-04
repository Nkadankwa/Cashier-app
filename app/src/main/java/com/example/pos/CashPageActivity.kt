package com.example.pos

import android.Manifest
import android.content.ContentValues
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.provider.MediaStore
import android.provider.Settings
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.example.pos.Casher.Activity.GlobalObject
import com.example.pos.Casher.BLL.CashPageBLL
import com.example.pos.Casher.BLL.ProductInfoBLL
import com.example.pos.Casher.Beans.Db_productinfo
import com.example.pos.Casher.utils.DBHelper
import java.io.IOException
import java.io.OutputStreamWriter
import java.io.PrintWriter
import java.text.DecimalFormat

class CashPageActivity : AppCompatActivity() {
    private lateinit var labelCasherName: TextView
    private lateinit var labelCasherCode: TextView
    private lateinit var cashmachineCode: TextView
    private lateinit var labelCashmachineStatus: TextView
    private lateinit var total: TextView
    private lateinit var prodcodeTxtField: EditText
    private lateinit var payment: EditText
    private lateinit var change: TextView
    private lateinit var listView1: ListView
    private lateinit var btnLogout: Button
    private lateinit var btnAdd: Button
    private lateinit var btnCheck: Button
    private lateinit var btnPrint: Button
    private lateinit var dbHelper: DBHelper
    private lateinit var productInfoBLL: ProductInfoBLL
    private lateinit var cashPageBLL: CashPageBLL

    private val items = ArrayList<String>()
    private var itemsAdapter: ArrayAdapter<String>? = null
    private var totalAmount = 0f
    private var changeAmount = 0f
    private val df = DecimalFormat("#.00")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.cashercashpage)

        dbHelper = DBHelper(this)
        productInfoBLL = ProductInfoBLL(dbHelper)
        cashPageBLL = CashPageBLL(dbHelper)

        labelCasherName = findViewById(R.id.label_cashername)
        labelCasherCode = findViewById(R.id.label_cashercode)
        cashmachineCode = findViewById(R.id.cashmachinecode)
        labelCashmachineStatus = findViewById(R.id.label_cashmachinestatus)
        total = findViewById(R.id.Total)
        prodcodeTxtField = findViewById(R.id.prodcode_txtfield)
        payment = findViewById(R.id.Payment)
        change = findViewById(R.id.Change)
        listView1 = findViewById(R.id.listView1)
        btnAdd = findViewById(R.id.btn_add)
        btnCheck = findViewById(R.id.btn_check)
        btnPrint = findViewById(R.id.btn_print)
        btnLogout = findViewById(R.id.btn_logout)

        itemsAdapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, items)
        listView1.adapter = itemsAdapter

        labelCasherName.text = GlobalObject.currentcasher?.casher_Name ?: ""
        labelCasherCode.text = GlobalObject.currentcasher?.casher_Code ?: ""
        cashmachineCode.text = "Machine code: " + GlobalObject.cashmachineinfo.cashMachineInfo_Code
        labelCashmachineStatus.text = GlobalObject.cashmachineinfo.cashMachineInfo_Status

        btnAdd.setOnClickListener { onBtnAddButtonClick() }
        btnCheck.setOnClickListener { onBtnCheckButtonClick() }
        btnLogout.setOnClickListener { finish() }
        btnPrint.setOnClickListener { requestStoragePermission() }

        payment.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                updateChange()
            }

            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun onBtnAddButtonClick() {
        val prodCode = prodcodeTxtField.text.toString()
        if (prodCode.isNotEmpty()) {
            try {
                val result = cashPageBLL.getProductInfoByCode(prodCode)
                val message = result.first
                val productinfo = result.second

                if ("Product found" == message) {
                    val itemEntry = prodCode + " - " + productinfo?.Product_Name
                    items.add(itemEntry)
                    totalAmount += productinfo!!.Product_NormalPrice.toFloat()
                    updateTotals()
                    prodcodeTxtField.setText("")
                    itemsAdapter?.notifyDataSetChanged()
                } else {
                    Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                e.printStackTrace()
                Toast.makeText(this, "Error retrieving product information", Toast.LENGTH_SHORT).show()
            }
        } else {
            Toast.makeText(this, "Please enter a product code", Toast.LENGTH_SHORT).show()
        }
    }

    private fun onBtnCheckButtonClick() {
        val prodCode = prodcodeTxtField.text.toString()
        if (prodCode.isNotEmpty()) {
            try {
                val result = cashPageBLL.getProductInfoByCode(prodCode)
                val message = result.first
                val productinfo = result.second

                if ("Product found" == message) {
                    Toast.makeText(
                        this,
                        "Product: " + productinfo?.Product_Name +
                                " Price: " + productinfo?.Product_NormalPrice,
                        Toast.LENGTH_LONG
                    ).show()
                } else {
                    Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                e.printStackTrace()
                Toast.makeText(
                    this,
                    "Error checking product information: " + e.message,
                    Toast.LENGTH_SHORT
                ).show()
            }
        } else {
            Toast.makeText(this, "Please enter a product code", Toast.LENGTH_SHORT).show()
        }
    }

    private fun updateTotals() {
        total.text = formatFloat(totalAmount)
        updateChange()
    }

    private fun updateChange() {
        try {
            val paymentAmount = payment.text.toString().toFloat()
            changeAmount = paymentAmount - totalAmount
            change.text = formatFloat(changeAmount)
        } catch (e: NumberFormatException) {
            change.text = "Invalid payment amount"
        }
    }

    private fun formatFloat(value: Float): String {
        return df.format(value.toDouble())
    }

    @RequiresApi(Build.VERSION_CODES.M)
    private fun requestStoragePermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            if (!Environment.isExternalStorageManager()) {
                try {
                    val intent = Intent(Settings.ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION)
                    intent.addCategory("android.intent.category.DEFAULT")
                    intent.data = android.net.Uri.parse(String.format("package:%s", applicationContext.packageName))
                    startActivityForResult(intent, 2296)
                } catch (e: Exception) {
                    val intent = Intent()
                    intent.action = Settings.ACTION_MANAGE_ALL_FILES_ACCESS_PERMISSION
                    startActivityForResult(intent, 2296)
                }
            } else {
                printBill()
            }
        } else {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE)
                != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this,
                    arrayOf(Manifest.permission.WRITE_EXTERNAL_STORAGE),
                    REQUEST_PERMISSION_CODE)
            } else {
                printBill()
            }
        }
    }

    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<String>, grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        when (requestCode) {
            REQUEST_PERMISSION_CODE -> {
                if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                    printBill()
                } else {
                    Toast.makeText(this, "Permission Denied", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    private fun printBill() {
        try {
            val fileName = "Bill_" + System.currentTimeMillis() + ".txt"
            var fos: OutputStreamWriter? = null
            var printWriter: PrintWriter? = null

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                val values = ContentValues().apply {
                    put(MediaStore.MediaColumns.DISPLAY_NAME, fileName)
                    put(MediaStore.MediaColumns.MIME_TYPE, "text/plain")
                    put(MediaStore.MediaColumns.RELATIVE_PATH, Environment.DIRECTORY_DOCUMENTS)
                }

                val uri = contentResolver.insert(MediaStore.Files.getContentUri("external"), values)
                if (uri != null) {
                    fos = OutputStreamWriter(contentResolver.openOutputStream(uri))
                    printWriter = PrintWriter(fos)
                }
            } else {
                val path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS)
                val file = java.io.File(path, fileName)
                fos = OutputStreamWriter(java.io.FileOutputStream(file))
                printWriter = PrintWriter(fos)
            }

            if (printWriter != null) {
                printWriter.println("------- Bill -------")
                printWriter.println("Casher: " + GlobalObject.currentcasher?.casher_Name)
                printWriter.println("--------------------")
                for (item in items) {
                    printWriter.println(item)
                }
                printWriter.println("--------------------")
                printWriter.println("Total: " + formatFloat(totalAmount))
                printWriter.println("Payment: " + formatFloat(payment.text.toString().toFloat()))
                printWriter.println("Change: " + formatFloat(changeAmount))
                printWriter.println("--------------------")
                printWriter.flush()
                printWriter.close()
                fos?.close()
                Toast.makeText(this, "Bill printed successfully", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Error printing bill", Toast.LENGTH_SHORT).show()
            }
        } catch (e: IOException) {
            e.printStackTrace()
            Toast.makeText(this, "Error printing bill: " + e.message, Toast.LENGTH_SHORT).show()
        } catch (e: NumberFormatException) {
            Toast.makeText(this, "Invalid payment amount", Toast.LENGTH_SHORT).show()
        }
    }

    companion object {
        private val df = DecimalFormat("#.00")
        private const val REQUEST_PERMISSION_CODE = 100
    }
}

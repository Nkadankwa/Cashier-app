package com.example.pos.Casher.BLL

import android.text.Editable
import android.text.TextWatcher
import android.util.Pair
import com.example.pos.Casher.Beans.Db_casher
import com.example.pos.Casher.Beans.Db_productinfo
import com.example.pos.Casher.utils.DBHelper

class CashPageBLL(dbHelper: DBHelper?) {
    private lateinit var dbHelper: DBHelper

    // Constructor to initialize with DBHelper
    init {
        requireNotNull(dbHelper) { "DBHelper must not be null" }
        this.dbHelper = dbHelper
    }

    fun getProductInfoByCode(code: String): Pair<String, Db_productinfo?> {
        // Initialize ProductInfoBLL with DBHelper
        val productInfoBLL = ProductInfoBLL(dbHelper)
        val productinfo = productInfoBLL.getProductInfoByCode(code)
        if (productinfo == null) {
            return Pair("Product not found", null)
        }
        return Pair("Product found", productinfo)
    }

    class SimpleTextWatcher : TextWatcher {
        override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}

        override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {
            // This should be handled in CashPageActivity
        }

        override fun afterTextChanged(s: Editable) {}
    }

    companion object {
        fun updateCasherOnlineStatus(currentcasher: Db_casher?) {
            // Implement this method if needed
        }
    }
}

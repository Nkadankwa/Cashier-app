package com.example.pos.Casher.utils

import android.annotation.SuppressLint
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import java.io.File
import java.io.FileWriter
import java.io.IOException
import java.io.PrintWriter
import java.util.Date

/**
 * Generate entity classes for SQLite database in Android
 */
class GenEntitySQLite(private val context: Context) {
    private val packageOutPath =
        "Beans" // Specify the path of the package where the entity will be generated
    private val authorName: String? = null // Author name
    private val tablename: String? = null // Table name
    private var tablenames: MutableList<String>? =
        null // Get all entity classes in the corresponding database (the entity classes need to be distinguished from other table names)
    private var colnames: MutableList<String>? = null // Column name collection
    private var colTypes: MutableList<String>? = null // Column type collection
    private var f_util = false // Whether to import the package java.util.*
    private var f_sql = false // Whether to import the package java.sql.*

    // Generate multiple entity classes
    private fun genEntity(tablenames: List<String>, db: SQLiteDatabase) {
        for (tablename in tablenames) {
            this.genEntity(tablename, db)
        }
    }

    // Generate a single entity class
    @SuppressLint("Range")
    private fun genEntity(tablename: String?, db: SQLiteDatabase) {
        val sql = "PRAGMA table_info($tablename)"
        var cursor: Cursor? = null
        try {
            cursor = db.rawQuery(sql, null)
            colnames = ArrayList()
            colTypes = ArrayList()

            while (cursor.moveToNext()) {
                (colnames as ArrayList<String>).add(cursor.getString(cursor.getColumnIndex("name")))
                (colTypes as ArrayList<String>).add(cursor.getString(cursor.getColumnIndex("type")))

                if (cursor.getString(cursor.getColumnIndex("type"))
                        .equals("datetime", ignoreCase = true)
                ) {
                    f_util = true
                }
                if (cursor.getString(cursor.getColumnIndex("type"))
                        .equals("blob", ignoreCase = true)
                    || cursor.getString(cursor.getColumnIndex("type"))
                        .equals("text", ignoreCase = true)
                ) {
                    f_sql = true
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        } finally {
            cursor?.close()
        }

        // Generate the code in memory
        val content = parse(tablename)

        // Write to the file
        try {
            val directory = context.filesDir // Android-specific way to get app directory
            var outputPath = directory.absolutePath + "/" + packageOutPath.replace(".", "/") + "/"
            val path = File(outputPath)
            if (!path.exists() && !path.isDirectory) {
                path.mkdirs() // Create directories if they don't exist
            }

            outputPath += initcap(tablename) + ".java"
            val file = File(outputPath)
            if (!file.exists()) {
                file.createNewFile()
            }

            val fw = FileWriter(file)
            val pw = PrintWriter(fw)
            pw.println(content)
            pw.flush()
            pw.close()
        } catch (e: IOException) {
            e.printStackTrace()
        }
    }

    // Get all entity table names
    fun getAllEntityTable(db: SQLiteDatabase, tablenames: MutableList<String>) {
        var cursor: Cursor? = null
        try {
            cursor = db.rawQuery("SELECT name FROM sqlite_master WHERE type='table'", null)
            while (cursor.moveToNext()) {
                tablenames.add(cursor.getString(0))
            }
        } catch (e: Exception) {
            e.printStackTrace()
        } finally {
            cursor?.close()
        }
    }

    private fun parse(tablename: String?): String {
        val sb = StringBuilder()

        if (f_util) {
            sb.append("import java.util.Date;\r\n")
        }
        if (f_sql) {
            sb.append("import java.sql.*;\r\n")
        }
        sb.append("package " + this.packageOutPath + ";\r\n")
        sb.append("\r\n")
        sb.append("   /**\r\n")
        sb.append("    * $tablename entity class\r\n")
        sb.append("    * " + Date() + " " + this.authorName + "\r\n")
        sb.append("    */ \r\n")
        sb.append(
            """
    
    
    public class ${initcap(tablename)}{
    
    """.trimIndent()
        )
        processAllAttrs(sb) // Attributes
        processAllMethod(sb) // Get and set methods
        sb.append("}\r\n")

        return sb.toString()
    }

    private fun processAllAttrs(sb: StringBuilder) {
        for (i in colnames!!.indices) {
            sb.append(
                "\tprivate " + sqlType2JavaType(colTypes!![i]) + " "
                        + colnames!![i] + ";\r\n"
            )
        }
    }

    private fun processAllMethod(sb: StringBuilder) {
        for (i in colnames!!.indices) {
            sb.append(
                "\tpublic void set" + initcap(colnames!![i]) + "("
                        + sqlType2JavaType(colTypes!![i]) + " " + colnames!![i]
                        + "){\r\n"
            )
            sb.append(
                "\t\tthis." + colnames!![i] + "=" + colnames!![i]
                        + ";\r\n"
            )
            sb.append("\t}\r\n")

            sb.append(
                "\tpublic " + sqlType2JavaType(colTypes!![i]) + " get"
                        + initcap(colnames!![i]) + "(){\r\n"
            )
            sb.append("\t\treturn " + colnames!![i] + ";\r\n")
            sb.append("\t}\r\n")
        }
    }

    private fun initcap(str: String?): String? {
        if (str == null || str.isEmpty()) {
            return str
        }
        val ch = str.toCharArray()
        if (ch[0] >= 'a' && ch[0] <= 'z') {
            ch[0] = (ch[0].code - 32).toChar()
        }
        return String(ch)
    }

    private fun sqlType2JavaType(sqlType: String): String {
        if (sqlType.equals("bit", ignoreCase = true)) {
            return "boolean"
        } else if (sqlType.equals("tinyint", ignoreCase = true)) {
            return "byte"
        } else if (sqlType.equals("smallint", ignoreCase = true)) {
            return "short"
        } else if (sqlType.equals("int", ignoreCase = true)) {
            return "int"
        } else if (sqlType.equals("bigint", ignoreCase = true)) {
            return "long"
        } else if (sqlType.equals("float", ignoreCase = true)) {
            return "float"
        } else if (sqlType.equals("decimal", ignoreCase = true)
            || sqlType.equals("numeric", ignoreCase = true)
            || sqlType.equals("real", ignoreCase = true)
            || sqlType.equals("money", ignoreCase = true)
            || sqlType.equals("smallmoney", ignoreCase = true)
        ) {
            return "double"
        } else if (sqlType.equals("varchar", ignoreCase = true)
            || sqlType.equals("char", ignoreCase = true)
            || sqlType.equals("nvarchar", ignoreCase = true)
            || sqlType.equals("nchar", ignoreCase = true)
            || sqlType.equals("text", ignoreCase = true)
            || sqlType.equals("MEDIUMTEXT", ignoreCase = true)
            || sqlType.equals("LONGTEXT", ignoreCase = true)
        ) {
            return "String"
        } else if (sqlType.equals("datetime", ignoreCase = true)) {
            return "Date"
        } else if (sqlType.equals("blob", ignoreCase = true)) {
            return "byte[]"
        }
        return "Object"
    }

    fun start() {
        val dbHelper: SQLiteOpenHelper =
            object : SQLiteOpenHelper(context, "db_cashsys.db", null, 1) {
                override fun onCreate(db: SQLiteDatabase) {
                    // No-op for this use case
                }

                override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
                    // No-op for this use case
                }
            }

        val db = dbHelper.writableDatabase
        val databasename = db.path
        if (databasename != null && databasename != "" && tablename != null && tablename != "") {
            println("databasename 和 tablename 不能同时存在")
        } else {
            if (databasename != null && databasename != "") {
                tablenames = ArrayList()
                getAllEntityTable(db, tablenames as ArrayList<String>)
                println(tablenames)
                genEntity(tablenames as ArrayList<String>, db)
            } else {
                genEntity(tablename, db)
            }

            db.close()
        }
    }
}


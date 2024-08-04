package com.example.pos

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.provider.Settings
import android.util.Log
import android.view.View
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.bumptech.glide.request.RequestOptions
import java.io.File

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.login)
        image()

        // Check permissions if necessary
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            // Scoped storage
            if (Environment.isExternalStorageManager()) {
                checkAndCreateFolder()
            } else {
                requestManageExternalStoragePermission()
            }
        } else {
            // For devices below Android 11
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE)
                != PackageManager.PERMISSION_GRANTED
            ) {
                ActivityCompat.requestPermissions(
                    this,
                    arrayOf(Manifest.permission.WRITE_EXTERNAL_STORAGE),
                    REQUEST_PERMISSION_CODE
                )
            } else {
                checkAndCreateFolder()
            }
        }

        findViewById<View>(R.id.btn_guest).setOnClickListener {
            startActivity(
                Intent(
                    this@MainActivity, ButtonPageActivity::class.java
                )
            )
        }
    }

    private fun checkAndCreateFolder() {
        val appName = getString(R.string.app_name)
        val mainFolder = File(getExternalFilesDir(null), appName)
        val buttonPageFolder = File(mainFolder, "ButtonPageActivity")

        if (!mainFolder.exists()) {
            if (mainFolder.mkdirs()) {
                createButtonPageFolder(buttonPageFolder)
            } else {
                Toast.makeText(this, "Failed to create main folder", Toast.LENGTH_SHORT).show()
            }
        } else {
            createButtonPageFolder(buttonPageFolder)
        }
    }

    private fun createButtonPageFolder(buttonPageFolder: File) {
        if (!buttonPageFolder.exists()) {
            if (buttonPageFolder.mkdirs()) {
                createActivitySubfolders(buttonPageFolder)
            } else {
                Toast.makeText(
                    this,
                    "Failed to create ButtonPageActivity folder",
                    Toast.LENGTH_SHORT
                ).show()
            }
        } else {
            createActivitySubfolders(buttonPageFolder)
        }
    }

    private fun createActivitySubfolders(buttonPageFolder: File) {
        val subfolderNames = arrayOf(
            "CalculatorActivity",
            "CashPageActivity",
        )

        for (folderName in subfolderNames) {
            val subfolder = File(buttonPageFolder, folderName)
            if (!subfolder.exists()) {
                if (subfolder.mkdirs()) {
                    Toast.makeText(this, "Subfolder $folderName created", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(
                        this,
                        "Failed to create subfolder $folderName",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }

    fun image() {
        val gifResource: Int = R.drawable.walking_duck

        val imageView = findViewById<ImageView>(R.id.gifImageView)

        Glide.with(this)
            .asGif()
            .load(gifResource)
            .apply(
                RequestOptions()
                    .diskCacheStrategy(DiskCacheStrategy.NONE)
                    .skipMemoryCache(true)
            )
            .transition(DrawableTransitionOptions.withCrossFade())
            .into(imageView)
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == REQUEST_PERMISSION_CODE) {
            if (grantResults.size > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                checkAndCreateFolder()
            } else {
                Log.d("MainActivity", "Permission denied: " + permissions[0])
                Toast.makeText(
                    this,
                    "Permission denied to access external storage",
                    Toast.LENGTH_SHORT
                ).show()
                // Optionally direct user to settings
                val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS)
                val uri = Uri.fromParts("package", packageName, null)
                intent.setData(uri)
                startActivity(intent)
            }
        }
    }

    private fun requestManageExternalStoragePermission() {
        val intent = Intent(Settings.ACTION_MANAGE_ALL_FILES_ACCESS_PERMISSION)
        startActivity(intent)
    }

    companion object {
        private const val REQUEST_PERMISSION_CODE = 100
    }
}

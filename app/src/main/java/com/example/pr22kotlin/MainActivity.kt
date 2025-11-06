package com.example.pr22kotlin

import android.content.Intent
import android.os.Bundle
import android.provider.MediaStore.Images
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.github.clans.fab.FloatingActionButton
import com.github.clans.fab.FloatingActionMenu

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

//------------------------------------------------------------------------------------------------------------------

        setupFloatingActionMenu()
    }

    private fun setupFloatingActionMenu() {
        val fabMenu = findViewById<FloatingActionMenu>(R.id.fabMenu)
        val fab1 = findViewById<FloatingActionButton>(R.id.fab1)
        val fab2 = findViewById<FloatingActionButton>(R.id.fab2)
        val fab3 = findViewById<FloatingActionButton>(R.id.fab3)
        val fab4 = findViewById<FloatingActionButton>(R.id.fab4)

        fab1.setOnClickListener {
            startActivity(Intent(this, pr13Compose::class.java))
            fabMenu.close(true)
        }

        fab2.setOnClickListener {
            startActivity(Intent(this, pr14Compose::class.java))
            fabMenu.close(true)
        }

        fab3.setOnClickListener {
            startActivity(Intent(this, pr15Compose::class.java))
            fabMenu.close(true)
        }

        fab4.setOnClickListener {
            startActivity(Intent(this, pr16Compose::class.java))
            fabMenu.close(true)
        }
    }
}
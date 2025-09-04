package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.myapplication.databinding.ActivityOptionsBinding

class options : AppCompatActivity() {


    private lateinit var binding: ActivityOptionsBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_options)

        binding = ActivityOptionsBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)


        val img1 = binding.client
        val img2 = binding.owner
        val img3 = binding.shock
        val img4 = binding.move

        img1.setOnClickListener {
            val intent = Intent(applicationContext, cpr::class.java)
            startActivity(intent)
        }
        img2.setOnClickListener {
            val intent = Intent(applicationContext, ControlBleeding::class.java)
            startActivity(intent)
        }

        img3.setOnClickListener {
            val intent = Intent(applicationContext, shok::class.java)
            startActivity(intent)
        }
        img4.setOnClickListener {
            val intent = Intent(applicationContext, MovePatient::class.java)
            startActivity(intent)
        }
    }
}
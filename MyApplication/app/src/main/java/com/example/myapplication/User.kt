package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.myapplication.databinding.ActivityOptionsBinding
import com.example.myapplication.databinding.ActivityUserBinding

class User : AppCompatActivity() {

    private lateinit var binding: ActivityUserBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_user)

        binding = ActivityUserBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)


        val img1 = binding.client
        val img2 = binding.owner
        val img3 = binding.driver


        img1.setOnClickListener {
            val intent = Intent(applicationContext, MainActivity::class.java)
            startActivity(intent)
        }
        img2.setOnClickListener {
            val intent = Intent(applicationContext, hospitallogin::class.java)
            startActivity(intent)
        }

        img3.setOnClickListener {
            val intent = Intent(applicationContext, Adminlogin::class.java)
            startActivity(intent)
        }
    }
}
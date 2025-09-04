package com.example.myapplication

import android.annotation.SuppressLint
import android.content.pm.PackageManager
import android.location.Geocoder
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.google.firebase.database.FirebaseDatabase
import java.io.IOException
import java.util.Locale

class sendrequest : AppCompatActivity() {

    var fusedLocationProviderClient: FusedLocationProviderClient? = null

    var lat: String? = null
    var log: String? = null
    var address: String? = null
    var dname:String?=null


    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sendrequest)


        dname = intent.getStringExtra("dname")


        fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(this)


        val edname = findViewById<EditText>(R.id.edname)
        val ednumber = findViewById<EditText>(R.id.ednumber)
        val eddes = findViewById<EditText>(R.id.eddiscrption)

        val btn = findViewById<Button>(R.id.btnsend)
        getlocation()

        btn.setOnClickListener {

            val name = edname.text.toString()
            val number = ednumber.text.toString()
            val des = eddes.text.toString()



            val data = FirebaseDatabase.getInstance().getReference().child("emergency")
            val service = Request(name,number,des, address,dname)


            data.push().setValue(service)

            Toast.makeText(applicationContext,"Uploaded", Toast.LENGTH_LONG).show()




        }






    }

    private fun getlocation() {
        //Toast.makeText(applicationContext,"location", Toast.LENGTH_LONG).show()
        if (ActivityCompat.checkSelfPermission(
                this,
                android.Manifest.permission.ACCESS_FINE_LOCATION
            )
            != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(
                this,
                android.Manifest.permission.ACCESS_COARSE_LOCATION
            )
            != PackageManager.PERMISSION_GRANTED
        ) {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(android.Manifest.permission.ACCESS_FINE_LOCATION),
                101
            )
            return
        }

        fusedLocationProviderClient!!.lastLocation.addOnSuccessListener { location ->
            if (location != null) {
                val geocoder = Geocoder(this@sendrequest, Locale.getDefault())
                try {
                    val addresses =
                        geocoder.getFromLocation(location.latitude, location.longitude, 1)


                    lat = addresses?.get(0)!!.latitude.toString()
                    log = addresses[0]!!.longitude.toString()
                    address = addresses.get(0).getAddressLine(0)
                    Toast.makeText(applicationContext, address.toString(), Toast.LENGTH_LONG).show()


                } catch (e: IOException) {
                    e.printStackTrace()
                }
            }
        }
    }
}
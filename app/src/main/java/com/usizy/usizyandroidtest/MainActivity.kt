package com.usizy.usizyandroidtest

import android.content.Intent
import android.os.Bundle
import com.google.android.material.floatingactionbutton.FloatingActionButton
import androidx.appcompat.app.AppCompatActivity
import com.clouddistrict.usizybuttonandroid.UsizyButton
import com.clouddistrict.usizybuttonandroid.ui.FormActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        setSupportActionBar(findViewById(R.id.toolbar))

        findViewById<FloatingActionButton>(R.id.fab).setOnClickListener {
            val intent = Intent(this, FormActivity::class.java)
            startActivity(intent)
        }


        val btnBaby = findViewById<UsizyButton>(R.id.btnBaby)
        btnBaby.productId = "BABY_UPPER"
    }
}
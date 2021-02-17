package com.demo.myapplication

import android.os.Bundle
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.usizy.sizebutton.UsizyButton
import com.usizy.sizebutton.listeners.UsizyButtonListenerAdapter
import com.usizy.sizebutton.model.UsizyButtonConfiguration
import com.usizy.sizequeryandroid.model.SaveRecommendResponse

class MainActivity : AppCompatActivity(), UsizyButtonListenerAdapter {

    private val productIds = arrayOf<String>(
        /*"BABY_UPPER",
        "BOY_FULL",
        "GIRL_FULL",
        "CHILD_FULL",
        "FEMALE_FULL",
        "MALE_FULL",
        "HUMAN",
        "PANT_WOMAN",
        "UNISEX_FULL"*/
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        setSupportActionBar(findViewById(R.id.toolbar))

        val btnBaby = findViewById<UsizyButton>(R.id.btnUsizy)
        val config = UsizyButtonConfiguration()
        config.productId = "BABY_UPPER"
        config.sid = "e482fd0064a311eb8b5f43f219986229"
        config.sk = "eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzI1NiJ9.eyJzaWQiOiJlNDgyZmQwMDY0YTMxMWViOGI1ZjQzZjIxOTk4NjIyOSIsInZAZSI6WzVdLCJ1aWQiOiJlNDgyZmQwMDY0YTMxMWViOGI1ZjQzZjIxOTk4NjIyOSJ9.brl5YQA4H-GG4SrAUiqu_wcbccQp4MxEmZkAEtwbXmg"
        config.user = "AnonymousUser"
        config.logoResId = R.drawable.mango
        btnBaby.initialize(config)
        findViewById<TextView>(R.id.title).text = config.productId
        btnBaby.setOnSizeListener(this)

        val myListAdapter = MyListAdapter(this, productIds)
        findViewById<ListView>(R.id.listView).adapter = myListAdapter
    }

    override fun onRecommendedSize(productId: String?, response: SaveRecommendResponse?) {
        Toast.makeText(this, " $productId: ${response?.usizySize}", Toast.LENGTH_SHORT).show()
    }
}
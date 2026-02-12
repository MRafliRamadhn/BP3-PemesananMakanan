package com.pab.pemesanan

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.ImageButton
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        // ===== BACK BUTTON =====
        val btnBack = findViewById<ImageButton>(R.id.btnBack)
        btnBack.setOnClickListener {
            finish()
        }

        // ===== ICON SOSIAL MEDIA =====
        val imgInstagram = findViewById<ImageView>(R.id.imgInstagram)
        val imgWhatsapp = findViewById<ImageView>(R.id.imgWhatsapp)

        // Instagram click
        imgInstagram.setOnClickListener {
            val instagramIntent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse("https://www.instagram.com/rmdhannnnnnnnnnnnn?igsh=dm9zdTZqMWc3eTU4") // ganti dengan akun Instagram kamu
            )
            startActivity(instagramIntent)
        }

        // WhatsApp click
        imgWhatsapp.setOnClickListener {
            val whatsappIntent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse("https://wa.me/628990745458") // ganti dengan nomor WhatsApp
            )
            startActivity(whatsappIntent)
        }

        // ===== BOTTOM NAVIGATION =====
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNav)
        bottomNav.selectedItemId = R.id.menu_profile // set default selected menu

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.menu_home -> {
                    startActivity(Intent(this, HomeActivity::class.java))
                    finish()
                    true
                }
                R.id.menu_favorite -> {
                    startActivity(Intent(this, FavoriteActivity::class.java))
                    finish()
                    true
                }
                R.id.menu_order -> {
                    startActivity(Intent(this, OrderActivity::class.java))
                    finish()
                    true
                }
                R.id.menu_profile -> true
                else -> false
            }
        }
    }
}

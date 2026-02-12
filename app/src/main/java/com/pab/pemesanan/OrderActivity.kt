package com.pab.pemesanan

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class OrderActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order)

        val txtNama = findViewById<TextView>(R.id.txtNamaPemesan)
        val txtMeja = findViewById<TextView>(R.id.txtMeja)
        val txtCatatan = findViewById<TextView>(R.id.txtCatatan)
        val txtNoPesanan = findViewById<TextView>(R.id.txtNoPesanan)

        // MENU
        val txtNamaMenu = findViewById<TextView>(R.id.txtNamaMenu)
        val imgMenu = findViewById<ImageView>(R.id.imgMenu)

        // DATA DARI CART
        val nama = intent.getStringExtra("nama")
        val meja = intent.getStringExtra("no_meja")
        val catatan = intent.getStringExtra("catatan")
        val namaMenu = intent.getStringExtra("nama_menu")
        val imgMenuRes = intent.getIntExtra("img_menu", 0)

        // NOMOR PESANAN RANDOM
        val noPesanan = (100000..999999).random().toString()

        // SET KE UI
        txtNama.text = nama
        txtMeja.text = "Meja $meja"
        txtCatatan.text = "Catatan: ${catatan ?: "-"}"
        txtNoPesanan.text = "Nomor Pesanan   $noPesanan"

        txtNamaMenu.text = namaMenu
        if (imgMenuRes != 0) {
            imgMenu.setImageResource(imgMenuRes)
        }

        // BACK
        findViewById<ImageButton>(R.id.btnBack).setOnClickListener {
            finish()
        }

        // ===== BOTTOM NAVIGATION =====
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNav)
        bottomNav.selectedItemId = R.id.menu_order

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
                R.id.menu_order -> true
                R.id.menu_profile -> {
                    startActivity(Intent(this, ProfileActivity::class.java))
                    finish()
                    true
                }
                else -> false
            }
        }
    }
}

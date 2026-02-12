package com.pab.pemesanan

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // ===== Bottom Navigation =====
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNav)

        bottomNav.selectedItemId = R.id.menu_home

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {

                R.id.menu_home -> true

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

                R.id.menu_profile -> {
                    startActivity(Intent(this, ProfileActivity::class.java))
                    finish()
                    true
                }

                else -> false
            }
        }

        // ===== BUTTON TAMBAH MENU =====
        val btnTambah1 = findViewById<Button>(R.id.btnTambah1)
        val btnTambah2 = findViewById<Button>(R.id.btnTambah2)
        val btnTambah3 = findViewById<Button>(R.id.btnTambah3)

        btnTambah1.setOnClickListener {
            bukaKeranjang("Ayam Bakar Special", "Rp. 10.000")
        }

        btnTambah2.setOnClickListener {
            bukaKeranjang("Nasi Goreng", "Rp. 12.000")
        }

        btnTambah3.setOnClickListener {
            bukaKeranjang("Es Teh Manis", "Rp. 5.000")
        }
    }

    // ===== PINDAH KE KERANJANG =====
    private fun bukaKeranjang(nama: String, harga: String) {
        val intent = Intent(this, CartActivity::class.java)
        intent.putExtra("nama_menu", nama)
        intent.putExtra("harga_menu", harga)
        startActivity(intent)
    }
}

package com.pab.pemesanan

import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class CartActivity : AppCompatActivity() {

    private var qty = 1
    private val hargaSatuan = 10000

    // ✅ DATA MENU (INI YANG SEBELUMNYA BELUM ADA)
    private val namaMenu = "Ayam Bakar"
    private val gambarMenu = R.drawable.ayam_bakar   // pastikan ada di drawable

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        val btnBack = findViewById<ImageView>(R.id.btnBack)

        val etNama = findViewById<EditText>(R.id.etNama)
        val etNoMeja = findViewById<EditText>(R.id.etNoMeja)
        val etCatatan = findViewById<EditText>(R.id.etCatatan)

        val txtQty = findViewById<TextView>(R.id.txtQty)
        val btnMinus = findViewById<TextView>(R.id.btnMinus)
        val btnPlus = findViewById<TextView>(R.id.btnPlus)

        val txtJumlahItem = findViewById<TextView>(R.id.txtJumlahItem)
        val txtTotalHarga = findViewById<TextView>(R.id.txtTotalHarga)
        val btnPesan = findViewById<MaterialButton>(R.id.btnPesan)

        updateHarga(txtQty, txtJumlahItem, txtTotalHarga)

        btnBack.setOnClickListener { finish() }

        btnPlus.setOnClickListener {
            qty++
            updateHarga(txtQty, txtJumlahItem, txtTotalHarga)
        }

        btnMinus.setOnClickListener {
            if (qty > 1) {
                qty--
                updateHarga(txtQty, txtJumlahItem, txtTotalHarga)
            }
        }

        // ✅ PESAN
        btnPesan.setOnClickListener {
            val nama = etNama.text.toString().trim()
            val noMeja = etNoMeja.text.toString().trim()
            val catatan = etCatatan.text.toString().trim()

            if (nama.isEmpty()) {
                Toast.makeText(this, "Nama pemesan harus diisi", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (noMeja.isEmpty()) {
                Toast.makeText(this, "Nomor meja harus diisi", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val intent = Intent(this, OrderActivity::class.java)
            intent.putExtra("nama", nama)
            intent.putExtra("no_meja", noMeja)
            intent.putExtra("catatan", catatan)
            intent.putExtra("qty", qty)
            intent.putExtra("total", hargaSatuan * qty)

            // ✅ INI YANG PENTING
            intent.putExtra("nama_menu", namaMenu)
            intent.putExtra("img_menu", gambarMenu)

            startActivity(intent)
        }
    }

    private fun updateHarga(
        txtQty: TextView,
        txtJumlahItem: TextView,
        txtTotalHarga: TextView
    ) {
        txtQty.text = qty.toString()
        txtJumlahItem.text = "$qty Item"
        txtTotalHarga.text = "Rp. ${hargaSatuan * qty}"
    }
}

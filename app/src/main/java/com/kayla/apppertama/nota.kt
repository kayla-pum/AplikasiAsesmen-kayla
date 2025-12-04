package com.kayla.apppertama

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.*

class nota : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_nota) // Pastikan ini sesuai dengan nama file XML

        // Ambil data dari Intent yang dikirim dari ecommers.kt
        val totalPrice = intent.getIntExtra("TOTAL_PRICE", 0)
        val totalItems = intent.getIntExtra("TOTAL_ITEMS", 0)
        val grandTotal = intent.getIntExtra("GRAND_TOTAL", 0)
        val taxAmount = intent.getIntExtra("TAX_AMOUNT", 0)
        val tipAmount = intent.getIntExtra("TIP_AMOUNT", 0)
        val discountAmount = intent.getIntExtra("DISCOUNT_AMOUNT", 0)
        val paymentMethod = intent.getStringExtra("PAYMENT_METHOD") ?: "Cash / Tunal"
        val selectedProducts = intent.getStringArrayListExtra("SELECTED_PRODUCTS")

        // Setup tampilan dengan data yang diterima
        setupReceiptDisplay(totalPrice, selectedProducts)
    }

    private fun setupReceiptDisplay(
        totalPrice: Int,
        selectedProducts: List<String>?
    ) {
        // Set Total Payment
        val tvTotalPayment = findViewById<TextView>(R.id.tvTotalPayment)
        tvTotalPayment.text = formatRupiah(totalPrice)

        // Tampilkan item pesanan
        displayOrderItems(selectedProducts)
    }

    private fun displayOrderItems(selectedProducts: List<String>?) {
        val container = findViewById<LinearLayout>(R.id.containerOrderItems)
        container.removeAllViews()

        if (selectedProducts == null || selectedProducts.isEmpty()) {
            // Tambahkan pesan jika tidak ada item
            val emptyText = TextView(this).apply {
                text = "Tidak ada item pesanan"
                textSize = 14f
                setPadding(0, 8, 0, 8)
            }
            container.addView(emptyText)
            return
        }

        // Tambahkan setiap produk ke container
        selectedProducts.forEach { product ->
            val itemView = createOrderItemView(product)
            container.addView(itemView)
        }
    }

    private fun createOrderItemView(product: String): LinearLayout {
        // Buat layout untuk satu item pesanan
        val itemLayout = LinearLayout(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            orientation = LinearLayout.HORIZONTAL
            setPadding(0, 8, 0, 8)
        }

        // Parse string produk (format: "Nama xQty = Rp. Harga")
        val parts = product.split(" = ")

        if (parts.size == 2) {
            val nameQty = parts[0] // Contoh: "LUNARÉ x2"
            val price = parts[1]   // Contoh: "Rp. 150.000"

            // Pisahkan nama dan quantity
            val xIndex = nameQty.indexOf(" x")
            if (xIndex != -1) {
                val productName = nameQty.substring(0, xIndex)
                val quantity = nameQty.substring(xIndex)

                // Container untuk nama dan quantity (kiri)
                val leftContainer = LinearLayout(this).apply {
                    layoutParams = LinearLayout.LayoutParams(
                        0,
                        LinearLayout.LayoutParams.WRAP_CONTENT,
                        1f  // Weight 1 agar mengambil sisa space
                    )
                    orientation = LinearLayout.VERTICAL
                }

                // Nama produk
                val tvProductName = TextView(this).apply {
                    text = productName
                    textSize = 16f
                }

                // Quantity
                val tvQuantity = TextView(this).apply {
                    text = quantity
                    textSize = 14f
                    setPadding(0, 4, 0, 0)
                }

                leftContainer.addView(tvProductName)
                leftContainer.addView(tvQuantity)

                // Harga (kanan)
                val tvPrice = TextView(this).apply {
                    text = price
                    textSize = 16f
                    textAlignment = TextView.TEXT_ALIGNMENT_TEXT_END
                }

                // Tambahkan ke layout utama
                itemLayout.addView(leftContainer)
                itemLayout.addView(tvPrice)
            } else {
                // Fallback jika format tidak sesuai
                val tvSimple = TextView(this).apply {
                    text = product
                    textSize = 16f
                }
                itemLayout.addView(tvSimple)
            }
        } else {
            // Fallback untuk format yang tidak sesuai
            val tvSimple = TextView(this).apply {
                text = product
                textSize = 16f
            }
            itemLayout.addView(tvSimple)
        }

        return itemLayout
    }

    // Helper function untuk format Rupiah
    private fun formatRupiah(amount: Int): String {
        return "Rp. ${String.format("%,d", amount).replace(',', '.')}"
    }

    // Opsional: Fungsi untuk kembali ke ecommers
    fun backToShop(view: View) {
        finish() // Tutup activity nota dan kembali ke ecommers
    }
}
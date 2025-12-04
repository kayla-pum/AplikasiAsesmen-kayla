package com.kayla.apppertama

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class newEcommerse : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_new_ecommerse) // Buat layout pembayaran

        // 1. Ambil data dari Intent
        val totalPrice = intent.getIntExtra("TOTAL_PRICE", 0)
        val totalItems = intent.getIntExtra("TOTAL_ITEMS", 0)
        val selectedProducts = intent.getStringArrayListExtra("SELECTED_PRODUCTS")
        val productDetails = intent.getBundleExtra("PRODUCT_DETAILS")

        // 2. Tampilkan di UI
        displayOrderSummary(totalPrice, totalItems, selectedProducts)

        // 3. Setup tombol konfirmasi pembayaran
        setupPaymentButton(totalPrice)
    }

    private fun displayOrderSummary(totalPrice: Int, totalItems: Int, selectedProducts: List<String>?) {
        // TextView untuk total
        val tvTotalPrice = findViewById<TextView>(R.id.tvTotalPrice)
        val tvTotalItems = findViewById<TextView>(R.id.tvTotalItems)
        val tvProductList = findViewById<TextView>(R.id.tvProductList)

        // Format Rupiah
        val formattedTotal = formatRupiah(totalPrice)

        // Set text
        tvTotalPrice.text = "Total Pembayaran: $formattedTotal"
        tvTotalItems.text = "Jumlah Item: $totalItems"

        // Tampilkan daftar produk
        if (selectedProducts != null && selectedProducts.isNotEmpty()) {
            val productListText = StringBuilder("Detail Pesanan:\n")
            for (product in selectedProducts) {
                productListText.append("• $product\n")
            }
            tvProductList.text = productListText.toString()
        }
    }

    private fun setupPaymentButton(totalPrice: Int) {
        val btnConfirmPayment = findViewById<Button>(R.id.btnConfirmPayment)

        btnConfirmPayment.setOnClickListener {
            // Proses pembayaran di sini
            android.widget.Toast.makeText(
                this,
                "Pembayaran sebesar ${formatRupiah(totalPrice)} berhasil!",
                android.widget.Toast.LENGTH_LONG
            ).show()

            // Kembali ke halaman utama atau tampilkan struk
            finish()
        }
    }


    private fun formatRupiah(amount: Int): String {
        return "Rp. ${String.format("%,d", amount).replace(',', '.')}"
    }
}
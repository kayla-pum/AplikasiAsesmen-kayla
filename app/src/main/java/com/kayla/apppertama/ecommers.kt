package com.kayla.apppertama

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class ecommers : AppCompatActivity() {

    // Data produk
    private val products = listOf(
        ProductData("LUNARÉ", 75000, R.id.angka, R.id.minus, R.id.plus, R.id.harga),
        ProductData("VELVETA", 60000, R.id.angka2, R.id.minus2, R.id.plus2, R.id.harga2),
        ProductData("SERENITY", 85000, R.id.angka3, R.id.minus3, R.id.plus3, R.id.harga3),
        ProductData("BOTANICA", 90000, R.id.angka4, R.id.minus4, R.id.plus4, R.id.harga4),
        ProductData("Lūmen", 50000, R.id.angka5, R.id.minus5, R.id.plus5, R.id.harga5),
        ProductData("Celesta", 55000, R.id.angka6, R.id.minus6, R.id.plus6, R.id.harga6)
    )

    private lateinit var tvTotal: TextView
    private lateinit var cardTotal: CardView
    private val quantities = mutableListOf(0, 0, 0, 0, 0, 0)
    private var totalPrice = 0
    private var totalItems = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ecommers)

        tvTotal = findViewById(R.id.total)
        cardTotal = findViewById(R.id.cardTotal)

        setupAllProducts()
        setupTotalClick()
        updateTotalDisplay()
    }

    private fun setupAllProducts() {
        products.forEachIndexed { index, product ->
            setupProduct(index, product)
        }
    }

    private fun setupProduct(index: Int, product: ProductData) {
        val tvQuantity = findViewById<TextView>(product.quantityId)
        val btnMinus = findViewById<ImageView>(product.minusId)
        val btnPlus = findViewById<ImageView>(product.plusId)
        val tvPrice = findViewById<TextView>(product.priceId)

        tvPrice.text = "Rp. ${formatNumber(product.price)}"
        tvQuantity.text = quantities[index].toString()

        btnMinus.setOnClickListener {
            if (quantities[index] > 0) {
                quantities[index]--
                tvQuantity.text = quantities[index].toString()
                updateButtonState(btnMinus, quantities[index])
                updateTotalDisplay()
            }
        }

        btnPlus.setOnClickListener {
            quantities[index]++
            tvQuantity.text = quantities[index].toString()
            updateButtonState(btnMinus, quantities[index])
            updateTotalDisplay()
        }

        updateButtonState(btnMinus, quantities[index])
    }

    private fun setupTotalClick() {
        cardTotal.setOnClickListener {
            goToReceipt(it)
        }

        tvTotal.setOnClickListener {
            goToReceipt(it)
        }
    }

    private fun updateButtonState(button: ImageView, quantity: Int) {
        button.isEnabled = quantity > 0
        button.alpha = if (quantity > 0) 1f else 0.5f
    }

    private fun updateTotalDisplay() {
        totalPrice = 0
        totalItems = 0

        products.forEachIndexed { index, product ->
            totalPrice += quantities[index] * product.price
            totalItems += quantities[index]
        }

        if (totalItems > 0) {
            tvTotal.text = "Total: Rp. ${formatNumber(totalPrice)} ($totalItems item)"
            tvTotal.setTextColor(getColor(R.color.Navy))
            cardTotal.isClickable = true
            cardTotal.alpha = 1f
        } else {
            tvTotal.text = "Total Pesanan"
            tvTotal.setTextColor(getColor(R.color.Navy))
            cardTotal.isClickable = false
            cardTotal.alpha = 0.7f
        }
    }

    // ============ LANGSUNG KE NOTA (RECEIPT) ============
    fun goToReceipt(view: View) {
        if (totalItems == 0) {
            android.widget.Toast.makeText(this, "Tambahkan item terlebih dahulu!", android.widget.Toast.LENGTH_SHORT).show()
            return
        }

        // 1. Hitung biaya tambahan
        val tax = (totalPrice * 0.10).toInt()
        val tip = if (totalPrice > 100000) 10000 else 5000
        val discount = if (totalPrice > 200000) (totalPrice * 0.05).toInt() else 0
        val grandTotal = totalPrice + tax + tip - discount

        // 2. Buat Intent ke nota
        val intent = Intent(this, nota::class.java)

        // 3. Kirim data dasar
        intent.putExtra("TOTAL_PRICE", totalPrice)
        intent.putExtra("TOTAL_ITEMS", totalItems)
        intent.putExtra("GRAND_TOTAL", grandTotal)
        intent.putExtra("TAX_AMOUNT", tax)
        intent.putExtra("TIP_AMOUNT", tip)
        intent.putExtra("DISCOUNT_AMOUNT", discount)

        // 4. Kirim detail produk yang dipilih
        val selectedProducts = ArrayList<String>()
        products.forEachIndexed { index, product ->
            if (quantities[index] > 0) {
                val productTotal = quantities[index] * product.price
                selectedProducts.add("${product.name} x${quantities[index]} = Rp. ${formatNumber(productTotal)}")
            }
        }
        intent.putStringArrayListExtra("SELECTED_PRODUCTS", selectedProducts)

        // 5. Kirim data metode pembayaran (default Cash / Tunal)
        intent.putExtra("PAYMENT_METHOD", "Cash / Tunal")

        // 6. Mulai nota
        startActivity(intent)
    }

    fun resetAllOrders(view: View) {
        for (i in quantities.indices) {
            quantities[i] = 0
            val tvQuantity = findViewById<TextView>(products[i].quantityId)
            tvQuantity.text = "0"
            val btnMinus = findViewById<ImageView>(products[i].minusId)
            updateButtonState(btnMinus, 0)
        }
        updateTotalDisplay()
        android.widget.Toast.makeText(this, "Semua pesanan direset", android.widget.Toast.LENGTH_SHORT).show()
    }

    private fun formatNumber(number: Int): String {
        return String.format("%,d", number).replace(',', '.')
    }

    data class ProductData(
        val name: String,
        val price: Int,
        val quantityId: Int,
        val minusId: Int,
        val plusId: Int,
        val priceId: Int
    )
}
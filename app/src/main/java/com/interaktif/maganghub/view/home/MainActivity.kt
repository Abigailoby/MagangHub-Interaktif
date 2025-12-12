package com.interaktif.maganghub.view.home

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.interaktif.maganghub.adapter.CategoryAdapter
import com.interaktif.maganghub.adapter.ProductAdapter
import com.interaktif.maganghub.data.RetrofitClient
import com.interaktif.maganghub.databinding.ActivityMainBinding
import com.interaktif.maganghub.model.Product
import com.interaktif.maganghub.utils.SessionManager
import com.interaktif.maganghub.view.detail.DetailActivity
import com.interaktif.maganghub.view.login.LoginActivity
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var session: SessionManager

    private val productAdapter = ProductAdapter(mutableListOf()) { product ->
        onProductClick(product)
    }

    private val categoryAdapter = CategoryAdapter { category ->
        filterProducts(category)
    }

    private var fullProductList: List<Product> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        session = SessionManager(this)

        if (!session.isLoggedIn()) {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
            return
        }

        setupRecyclerViews()
        fetchProducts()

        binding.btnLogout.setOnClickListener {
            session.logout()
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }

    private fun setupRecyclerViews() {
        binding.rvProducts.layoutManager = LinearLayoutManager(this)
        binding.rvProducts.adapter = productAdapter

        binding.rvCategories.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        binding.rvCategories.adapter = categoryAdapter
    }

    private fun onProductClick(product: Product) {
        val intent = Intent(this, DetailActivity::class.java)
        intent.putExtra("product", product)
        startActivity(intent)
    }

    private fun fetchProducts() {
        binding.progress.visibility = View.VISIBLE

        lifecycleScope.launch {
            try {
                val response = RetrofitClient.api.getProducts()
                if (response.isSuccessful) {
                    fullProductList = response.body() ?: emptyList()

                    productAdapter.setData(fullProductList)

                    val uniqueCategories = fullProductList
                        .mapNotNull { it.category }
                        .distinct()
                        .sorted()

                    categoryAdapter.setCategories(uniqueCategories)

                } else {
                    Toast.makeText(this@MainActivity, "Gagal mengambil data", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                e.printStackTrace()
                Toast.makeText(this@MainActivity, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
            } finally {
                binding.progress.visibility = View.GONE
            }
        }
    }

    private fun filterProducts(category: String) {
        if (category == "All") {
            productAdapter.setData(fullProductList)
        } else {
            val filteredList = fullProductList.filter {
                it.category.equals(category, ignoreCase = true)
            }
            productAdapter.setData(filteredList)
        }
    }
}
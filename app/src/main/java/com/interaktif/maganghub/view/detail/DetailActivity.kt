package com.interaktif.maganghub.view.detail

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.interaktif.maganghub.databinding.ActivityDetailBinding
import com.interaktif.maganghub.model.Product

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.hide()

        val product: Product? = intent.getParcelableExtra("product")

        if (product != null) {
            showProductDetails(product)
        }

        binding.btnBack.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }
    }

    private fun showProductDetails(product: Product) {
        binding.tvDetailTitle.text = product.title

        binding.tvDetailPrice.text = "$ ${product.price}"


        binding.tvCategory.text = product.category?.uppercase()

        binding.tvDetailDesc.text = product.description ?: "No description available."

        binding.tvRating.text = product.rating.rate.toString()



        Glide.with(this)
            .load(product.image)
            .into(binding.imgDetail)
    }
}
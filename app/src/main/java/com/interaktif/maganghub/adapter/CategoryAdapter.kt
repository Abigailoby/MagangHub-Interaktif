package com.interaktif.maganghub.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.interaktif.maganghub.databinding.ItemCategoryBinding

class CategoryAdapter(
    private val onCategoryClick: (String) -> Unit
) : RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder>() {

    private val categories = mutableListOf<String>()
    private var selectedPosition = 0

    inner class CategoryViewHolder(private val binding: ItemCategoryBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(category: String, position: Int) {
            binding.tvCategoryName.text = category.replaceFirstChar { it.uppercase() }

            if (position == selectedPosition) {
                binding.cardCategory.setCardBackgroundColor(Color.parseColor("#2979FF"))
                binding.tvCategoryName.setTextColor(Color.WHITE)
            } else {
                binding.cardCategory.setCardBackgroundColor(Color.parseColor("#1F2639"))
                binding.tvCategoryName.setTextColor(Color.parseColor("#AAAAAA"))
            }

            binding.root.setOnClickListener {
                val previousPosition = selectedPosition
                selectedPosition = adapterPosition

                notifyItemChanged(previousPosition)
                notifyItemChanged(selectedPosition)

                onCategoryClick(category)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = ItemCategoryBinding.inflate(inflater, parent, false)
        return CategoryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        holder.bind(categories[position], position)
    }

    override fun getItemCount(): Int = categories.size

    fun setCategories(newCategories: List<String>) {
        categories.clear()
        categories.add("All")
        categories.addAll(newCategories)
        notifyDataSetChanged()
    }
}
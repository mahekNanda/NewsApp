package com.example.newsapp.ui.home.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.newsapp.databinding.ItemTrendingNewsBinding
import com.example.newsapp.domain.model.NewsArticle

class TrendingNewsAdapter(
    private val onItemClick: (NewsArticle) -> Unit
) : RecyclerView.Adapter<TrendingNewsAdapter.TrendingViewHolder>() {

    private val items = mutableListOf<NewsArticle>()

    inner class TrendingViewHolder(
        private val binding: ItemTrendingNewsBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: NewsArticle) {
            binding.tvTrendingCategory.text = item.category
            binding.tvTrendingTitle.text = item.title
            binding.tvTrendingSource.text = "${item.sourceName} • ${item.publishedAt}"

            Glide.with(binding.ivTrendingImage.context)
                .load(item.imageUrl)
                .placeholder(android.R.drawable.ic_menu_gallery)
                .error(android.R.drawable.ic_menu_gallery)
                .into(binding.ivTrendingImage)

            binding.root.setOnClickListener {
                onItemClick(item)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TrendingViewHolder {
        val binding = ItemTrendingNewsBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return TrendingViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TrendingViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    fun submitList(list: List<NewsArticle>) {
        items.clear()
        items.addAll(list)
        notifyDataSetChanged()
    }
}
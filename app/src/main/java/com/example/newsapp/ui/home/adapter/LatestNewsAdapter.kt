package com.example.newsapp.ui.home.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.newsapp.databinding.ItemLatestNewsBinding
import com.example.newsapp.domain.model.NewsArticle

class LatestNewsAdapter(
    private val onItemClick: (NewsArticle) -> Unit
) : RecyclerView.Adapter<LatestNewsAdapter.LatestViewHolder>() {

    private val items = mutableListOf<NewsArticle>()

    inner class LatestViewHolder(
        private val binding: ItemLatestNewsBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: NewsArticle) {
            binding.tvNewsCategory.text = item.category
            binding.tvNewsTitle.text = item.title
            binding.tvNewsSource.text = "${item.sourceName} • ${item.publishedAt}"

            Glide.with(binding.ivNewsImage.context)
                .load(item.imageUrl)
                .placeholder(android.R.drawable.ic_menu_gallery)
                .error(android.R.drawable.ic_menu_gallery)
                .into(binding.ivNewsImage)

            binding.root.setOnClickListener {
                onItemClick(item)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LatestViewHolder {
        val binding = ItemLatestNewsBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return LatestViewHolder(binding)
    }

    override fun onBindViewHolder(holder: LatestViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    fun submitList(list: List<NewsArticle>) {
        items.clear()
        items.addAll(list)
        notifyDataSetChanged()
    }
}
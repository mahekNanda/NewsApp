package com.example.newsapp.ui.detail

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.bumptech.glide.Glide
import com.example.newsapp.R
import com.example.newsapp.databinding.FragmentNewsDetailBinding

class NewsDetailFragment : Fragment(R.layout.fragment_news_detail) {

    private var _binding: FragmentNewsDetailBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        _binding = FragmentNewsDetailBinding.bind(view)

        val title = arguments?.getString("title").orEmpty()
        val imageUrl = arguments?.getString("imageUrl").orEmpty()
        val sourceName = arguments?.getString("sourceName").orEmpty()
        val publishedAt = arguments?.getString("publishedAt").orEmpty()
        val description = arguments?.getString("description").orEmpty()
        val content = arguments?.getString("content").orEmpty()
        val articleUrl = arguments?.getString("articleUrl").orEmpty()
        val category = arguments?.getString("category").orEmpty()

        binding.tvTitle.text = title
        binding.tvSourceName.text = sourceName
        binding.tvPublishedTime.text = publishedAt
        binding.tvCategory.text = category

        val fullText = when {
            content.isNotBlank() && content.length > description.length -> content
            description.isNotBlank() -> description
            else -> "No description available."
        }

        binding.tvDescription.text = fullText

        Glide.with(requireContext())
            .load(imageUrl)
            .placeholder(android.R.drawable.ic_menu_gallery)
            .error(android.R.drawable.ic_menu_gallery)
            .into(binding.ivNewsImage)

        binding.ivBack.setOnClickListener {
            findNavController().navigateUp()
        }

        binding.ivShare.setOnClickListener {
            shareNews(title, articleUrl)
        }

        binding.btnReadFullArticle.setOnClickListener {
            if (articleUrl.isNotBlank()) {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(articleUrl))
                startActivity(intent)
            }
        }

        setupBottomBar()
    }

    private fun setupBottomBar() {
        binding.bottomHome.setOnClickListener {
            findNavController().popBackStack(R.id.homeFragment, false)
        }

        binding.bottomBookmark.setOnClickListener {
            // later bookmark logic
        }

        binding.bottomProfile.setOnClickListener {
            // later profile logic
        }

        binding.bottomExplore.setOnClickListener {
            // later explore logic
        }
    }

    private fun shareNews(title: String, articleUrl: String) {
        val shareIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(
                Intent.EXTRA_TEXT,
                if (articleUrl.isNotBlank()) "$title\n\n$articleUrl" else title
            )
        }
        startActivity(Intent.createChooser(shareIntent, "Share news via"))
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
package com.example.newsapp.ui.home

import android.os.Bundle
import android.view.View
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.NavOptions
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.newsapp.R
import com.example.newsapp.databinding.FragmentHomeBinding
import com.example.newsapp.domain.model.NewsArticle
import com.example.newsapp.ui.auth.AuthViewModel
import com.example.newsapp.ui.home.adapter.CategoryAdapter
import com.example.newsapp.ui.home.adapter.LatestNewsAdapter
import com.example.newsapp.ui.home.adapter.TrendingNewsAdapter
import com.example.newsapp.ui.home.model.NewsCategory
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class HomeFragment : Fragment(R.layout.fragment_home) {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private val viewModel: HomeViewModel by viewModels()
    private val authViewModel: AuthViewModel by viewModels()

    private lateinit var trendingAdapter: TrendingNewsAdapter
    private lateinit var latestAdapter: LatestNewsAdapter
    private lateinit var categoryAdapter: CategoryAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentHomeBinding.bind(view)

        setupAdapters()
        setupCategories()
        observeUi()

        binding.tvLogout.setOnClickListener {
            authViewModel.logout()

            findNavController().navigate(
                R.id.loginFragment,
                null,
                NavOptions.Builder()
                    .setPopUpTo(R.id.nav_graph, true)
                    .build()
            )
        }
    }

    private fun setupAdapters() {
        trendingAdapter = TrendingNewsAdapter { article ->
            openDetailScreen(article)
        }

        latestAdapter = LatestNewsAdapter { article ->
            openDetailScreen(article)
        }

        categoryAdapter = CategoryAdapter { category ->
            viewModel.onCategorySelected(category.apiValue)
        }

        binding.rvTrending.apply {
            layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
            adapter = trendingAdapter
        }

        binding.rvCategories.apply {
            layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
            adapter = categoryAdapter
        }

        binding.rvLatestNews.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = latestAdapter
        }
    }

    private fun setupCategories() {
        categoryAdapter.submitList(
            listOf(
                NewsCategory("All", "general"),
                NewsCategory("Sports", "sports"),
                NewsCategory("Politics", "general"),
                NewsCategory("Business", "business"),
                NewsCategory("Health", "health"),
                NewsCategory("Science", "science"),
                NewsCategory("Tech", "technology")
            )
        )
    }

    private fun observeUi() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.uiState.collect { state ->
                binding.progressBar.visibility = if (state.isLoading) View.VISIBLE else View.GONE
                binding.tvError.visibility = if (state.error != null) View.VISIBLE else View.GONE
                binding.tvError.text = state.error ?: ""

                trendingAdapter.submitList(state.trendingNews)
                latestAdapter.submitList(state.latestNews)
            }
        }
    }

    private fun openDetailScreen(article: NewsArticle) {
        findNavController().navigate(
            R.id.action_homeFragment_to_newsDetailFragment,
            bundleOf(
                "title" to article.title,
                "imageUrl" to article.imageUrl,
                "sourceName" to article.sourceName,
                "publishedAt" to article.publishedAt,
                "description" to article.description,
                "content" to article.content,
                "articleUrl" to article.articleUrl,
                "category" to article.category
            )
        )
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
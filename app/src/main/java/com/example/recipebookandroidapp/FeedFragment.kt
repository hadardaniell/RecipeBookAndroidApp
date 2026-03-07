package com.example.recipebookandroidapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.recipebookandroidapp.databinding.FragmentFeedBinding

class FeedFragment : Fragment() {

    private var _binding: FragmentFeedBinding? = null
    private val binding get() = _binding!!

    private val adapter = PostsAdapter()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFeedBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.feedList.layoutManager = LinearLayoutManager(requireContext())
        binding.feedList.adapter = adapter

        // להראות רשימה
        binding.loading.visibility = View.GONE
        binding.emptyState.visibility = View.GONE

        adapter.submitList(fakePosts())
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private fun fakePosts(): List<PostUiModel> = listOf(
        PostUiModel(
            id = "1",
            title = "Shakshuka Deluxe",
            author = "Hadar",
            timeAgo = "2h",
            description = "Spicy, rich, and perfect with fresh challah. One-pan magic.",
            imageUrl = "https://images.unsplash.com/photo-1604909053196-899f1f4c2a2c"
        ),
        PostUiModel(
            id = "2",
            title = "Creamy Pasta",
            author = "Noa",
            timeAgo = "5h",
            description = "Quick creamy pasta with mushrooms and parmesan. 15 minutes.",
            imageUrl = "https://images.unsplash.com/photo-1523986371872-9d3ba2e2f642"
        ),
        PostUiModel(
            id = "3",
            title = "Chocolate Brownies",
            author = "Asaf",
            timeAgo = "1d",
            description = "Fudgy center, crispy top. The only brownie recipe you’ll need.",
            imageUrl = "https://images.unsplash.com/photo-1606313564200-e75d5e30476c"
        )
    )
}
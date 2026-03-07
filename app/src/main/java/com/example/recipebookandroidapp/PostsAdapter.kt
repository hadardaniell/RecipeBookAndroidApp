package com.example.recipebookandroidapp

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.recipebookandroidapp.databinding.ItemPostBinding

class PostsAdapter :
    ListAdapter<PostUiModel, PostsAdapter.PostVH>(Diff) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostVH {
        val binding = ItemPostBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return PostVH(binding)
    }

    override fun onBindViewHolder(holder: PostVH, position: Int) {
        holder.bind(getItem(position))
    }

    class PostVH(private val binding: ItemPostBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: PostUiModel) {
            binding.postTitle.text = item.title
            binding.postMeta.text = "by ${item.author} • ${item.timeAgo}"
            binding.postDescription.text = item.description
        }
    }

    object Diff : DiffUtil.ItemCallback<PostUiModel>() {
        override fun areItemsTheSame(oldItem: PostUiModel, newItem: PostUiModel) =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: PostUiModel, newItem: PostUiModel) =
            oldItem == newItem
    }
}
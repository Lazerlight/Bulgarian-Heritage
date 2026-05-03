package com.example.bulgarianheritageguide.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.example.bulgarianheritageguide.R
import com.example.bulgarianheritageguide.databinding.ItemHeritageBinding
import com.example.bulgarianheritageguide.model.HeritageObject

data class HeritageCardItem(
    val item: HeritageObject,
    val isFavorite: Boolean,
    val rating: Float
)

class HeritageAdapter(
    private val onItemClick: (HeritageObject) -> Unit,
    private val onFavoriteClick: (HeritageObject, Boolean) -> Unit
) : ListAdapter<HeritageCardItem, HeritageAdapter.HeritageViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HeritageViewHolder {
        val binding = ItemHeritageBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return HeritageViewHolder(binding)
    }

    override fun onBindViewHolder(holder: HeritageViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class HeritageViewHolder(
        private val binding: ItemHeritageBinding
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(cardItem: HeritageCardItem) {
            binding.textName.text = cardItem.item.name
            binding.textShortDescription.text = cardItem.item.shortDescription
            binding.textCategory.text =
                binding.root.context.getString(cardItem.item.category.titleRes)
            binding.textRating.text =
                binding.root.context.getString(R.string.rating_format, cardItem.rating)
            binding.buttonFavorite.setImageResource(
                if (cardItem.isFavorite) R.drawable.ic_favorite else R.drawable.ic_favorite_border
            )

            Glide.with(binding.imageHeritage)
                .load(cardItem.item.imageUrl)
                .centerCrop()
                .diskCacheStrategy(DiskCacheStrategy.NONE)
                .skipMemoryCache(true)
                .placeholder(R.drawable.ic_image_placeholder)
                .into(binding.imageHeritage)

            binding.root.setOnClickListener { onItemClick(cardItem.item) }
            binding.buttonFavorite.setOnClickListener {
                onFavoriteClick(cardItem.item, cardItem.isFavorite)
            }
        }
    }

    private object DiffCallback : DiffUtil.ItemCallback<HeritageCardItem>() {
        override fun areItemsTheSame(oldItem: HeritageCardItem, newItem: HeritageCardItem): Boolean =
            oldItem.item.id == newItem.item.id

        override fun areContentsTheSame(oldItem: HeritageCardItem, newItem: HeritageCardItem): Boolean =
            oldItem == newItem
    }
}

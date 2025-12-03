package com.anggun.post7

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.anggun.post7.databinding.ItemBookBinding
import com.bumptech.glide.Glide

class BookAdapter(
    private var list: List<Book>,
    private val onClick: (Book) -> Unit
) : RecyclerView.Adapter<BookAdapter.ViewHolder>() {

    private val image = listOf(
        "https://raw.githubusercontent.com/fedeperin/potterapi/main/public/images/covers/1.png",
        "https://raw.githubusercontent.com/fedeperin/potterapi/main/public/images/covers/2.png",
        "https://raw.githubusercontent.com/fedeperin/potterapi/main/public/images/covers/3.png",
        "https://raw.githubusercontent.com/fedeperin/potterapi/main/public/images/covers/4.png",
        "https://raw.githubusercontent.com/fedeperin/potterapi/main/public/images/covers/5.png",
        "https://raw.githubusercontent.com/fedeperin/potterapi/main/public/images/covers/6.png",
        "https://raw.githubusercontent.com/fedeperin/potterapi/main/public/images/covers/7.png",
        "https://raw.githubusercontent.com/fedeperin/potterapi/main/public/images/covers/8.png"
    )
    inner class ViewHolder(val binding: ItemBookBinding)
        : RecyclerView.ViewHolder(binding.root) {
        fun bind(book: Book) {
            binding.txtTitle.text = book.title ?: "No Title"
            binding.txtRelease.text = book.releaseDate ?: "Unknown Release Date"
            val imageUrl = image[adapterPosition % image.size]
            Glide.with(itemView.context)
                .load(imageUrl)
                .into(binding.imageView)

            binding.root.setOnClickListener {
                onClick(book)
            }
        }

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemBookBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(list[position])
    }

    override fun getItemCount(): Int = list.size
}
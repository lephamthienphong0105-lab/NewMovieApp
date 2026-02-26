package com.example.movieapp.ui.view.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.movieapp.R
import com.example.movieapp.data.models.CastMember
// Nhớ import file Binding này (Android Studio có thể tự import khi bạn gõ)
import com.example.movieapp.databinding.ItemCastBinding

class CastAdapter(private val castList: List<CastMember>) :
    RecyclerView.Adapter<CastAdapter.CastViewHolder>() {

    class CastViewHolder(val binding: ItemCastBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CastViewHolder {
        val binding = ItemCastBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return CastViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CastViewHolder, position: Int) {
        val castMember = castList[position]

        Glide.with(holder.itemView.context)
            .load(castMember.imageUrl)
            .placeholder(R.drawable.black)
            .error(R.drawable.black)
            .into(holder.binding.imgActor)
    }

    override fun getItemCount() = castList.size
}
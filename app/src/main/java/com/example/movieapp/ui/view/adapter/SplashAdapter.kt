package com.example.movieapp.ui.view.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
// Import file binding (Android Studio sẽ tự sinh ra từ file item_splash.xml)
import com.example.movieapp.databinding.ItemSplashBinding

class SplashAdapter(private val imageList: List<Int?>) :
    RecyclerView.Adapter<SplashAdapter.SplashViewHolder>() {

    class SplashViewHolder(val binding: ItemSplashBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SplashViewHolder {
        val binding = ItemSplashBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return SplashViewHolder(binding)
    }

    override fun onBindViewHolder(holder: SplashViewHolder, position: Int) {
        val imageRes = imageList[position]
        if (imageRes != null) {
            holder.binding.imgPoster.setImageResource(imageRes)
        }
    }

    override fun getItemCount(): Int {
        return imageList.size
    }
}
package com.example.movieapp.ui.view.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.annotation.NonNull
import androidx.recyclerview.widget.RecyclerView
import com.example.movieapp.R

class SplashAdapter(private val imageList: List<Int?>) :
    RecyclerView.Adapter<SplashAdapter.ViewHolder?>() {
    @NonNull
    override fun onCreateViewHolder(@NonNull parent: ViewGroup, viewType: Int): ViewHolder {
        val view: View = LayoutInflater.from(parent.getContext())
            .inflate(R.layout.item_splash, parent, false)
        return ViewHolder(view)

    }


    override fun onBindViewHolder(@NonNull holder: ViewHolder, position: Int) {
        holder.imageView.setImageResource(imageList.get(position)!!)
    }

    override fun getItemCount(): Int {
        return imageList.size
    }

    class ViewHolder(@NonNull itemView: View) : RecyclerView.ViewHolder(itemView) {
        var imageView: ImageView

        init {
            imageView = itemView.findViewById<ImageView?>(R.id.imgPoster)
        }
    }
}
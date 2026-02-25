package com.example.movieapp.ui.view.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.movieapp.R
import com.example.movieapp.data.models.CastMember

class CastAdapter(private val castList: List<CastMember>) :
    RecyclerView.Adapter<CastAdapter.CastViewHolder>() {

    class CastViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imgActor: ImageView = view.findViewById(R.id.imgActor)
        val tvActorName: TextView = view.findViewById(R.id.tvActorName)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CastViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cast, parent, false)
        return CastViewHolder(view)
    }

    override fun onBindViewHolder(holder: CastViewHolder, position: Int) {
        val castMember = castList[position]
        holder.tvActorName.text = castMember.name

        Glide.with(holder.itemView.context)
            .load(castMember.imageUrl)
            .placeholder(R.drawable.black)
            .error(R.drawable.black)
            .into(holder.imgActor)
    }

    override fun getItemCount() = castList.size
}
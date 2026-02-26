package com.example.movieapp.ui.view.activity

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.example.movieapp.R
import com.example.movieapp.data.models.Movie
import com.example.movieapp.databinding.ActivityDetailBinding
import com.example.movieapp.ui.view.adapter.CastAdapter

class ActivityDetail : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    companion object {
        const val EXTRA_MOVIE_DATA = "MOVIE_DATA"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, 0, systemBars.right, systemBars.bottom)
            insets
        }

        val movie = intent.getSerializableExtra(EXTRA_MOVIE_DATA) as? Movie

        setupUI(movie)
        setupEvents()
    }

    private fun setupUI(movie: Movie?) {
        movie?.let {
            binding.tvTitle.text = it.title
            binding.tvDescription.text = it.description

            binding.ratingBar.rating = it.rating.toFloat()
            binding.tvRatingValue.text = "${it.rating}/5"

            Glide.with(this)
                .load(it.imageUrl)
                .placeholder(R.drawable.bg_activity_home)
                .into(binding.imgPoster)

            if (it.cast.isNotEmpty()) {
                binding.cast.apply {
                    layoutManager = LinearLayoutManager(this@ActivityDetail, LinearLayoutManager.HORIZONTAL, false)
                    adapter = CastAdapter(it.cast)
                }
            }
        }
    }

    private fun setupEvents() {
        binding.btnBack.setOnClickListener {
            finish()
        }
    }
}
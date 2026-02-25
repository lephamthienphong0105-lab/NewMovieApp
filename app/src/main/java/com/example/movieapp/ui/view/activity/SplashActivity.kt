package com.example.movieapp.ui.view.activity

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.StaggeredGridLayoutManager
import com.example.movieapp.R
import com.example.movieapp.databinding.ActivitySplashBinding
import com.example.movieapp.ui.view.adapter.SplashAdapter

class SplashActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySplashBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupAnimation()
        setupRecyclerView()


        binding.btnGo.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }

    private fun setupAnimation() {
        Handler(Looper.getMainLooper()).postDelayed({
            binding.btnGo.animate()
                .alpha(1f)
                .setDuration(1000)
                .start()
            binding.tvTitle.animate()
                .alpha(1f)
                .setDuration(1000)
                .start()
            binding.tvSubtitle.animate()
                .alpha(1f)
                .setDuration(1000)
                .start()
        }, 3000)
    }

    private fun setupRecyclerView() {
        val images = listOf(
            R.drawable.m1, R.drawable.m2, R.drawable.m3,
            R.drawable.m4, R.drawable.m5, R.drawable.m6
        )

        val splashAdapter = SplashAdapter(images)

        binding.recyclerSplash.apply {
            layoutManager = StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL)
            adapter = splashAdapter
        }
    }
}
package com.example.movieapp.ui.view.fragment

import HorizontalSpaceItemDecoration
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.movieapp.data.models.Movie
import com.example.movieapp.databinding.FragmentHomeBinding
import com.example.movieapp.ui.view.activity.ActivityDetail
import com.example.movieapp.ui.view.adapter.MovieAdapter
import com.example.movieapp.ui.viewmodel.HomeViewModel

class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private lateinit var popularAdapter: MovieAdapter
    private lateinit var todaysPickAdapter: MovieAdapter

    private lateinit var viewModel: HomeViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel = ViewModelProvider(this)[HomeViewModel::class.java]

        setupRecyclerViews()
        observeViewModel()
        viewModel.loadMovies()
    }

    private fun setupRecyclerViews() {
        val popularDecoration = HorizontalSpaceItemDecoration(
            space1 = getPx(20),
            space2 = getPx(20),
            defaultSpace = getPx(20)
        )
        popularAdapter = MovieAdapter { movie -> navigateToDetail(movie) }
        binding.rvPopular.apply {
            layoutManager = LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
            adapter = popularAdapter
            addItemDecoration(popularDecoration)
        }

        val todaysPickDecoration = HorizontalSpaceItemDecoration(
            space1 = getPx(19),
            space2 = getPx(11),
            defaultSpace = getPx(20)
        )
        todaysPickAdapter = MovieAdapter { movie -> navigateToDetail(movie) }
        binding.rvTodaysPick.apply {
            layoutManager = LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
            adapter = todaysPickAdapter
            addItemDecoration(todaysPickDecoration)
        }
    }
    private fun observeViewModel() {
        viewModel.movies.observe(viewLifecycleOwner) { movieList ->
            if (movieList.isNotEmpty()) {
                popularAdapter.submitList(movieList)
                todaysPickAdapter.submitList(movieList.reversed())

            }
        }
    }

    private fun navigateToDetail(movie: Movie) {
        val intent = Intent(requireContext(), ActivityDetail::class.java)
        val bundle = Bundle()
        bundle.putSerializable(ActivityDetail.EXTRA_MOVIE_DATA, movie)

        intent.putExtras(bundle)
        startActivity(intent)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
    private fun getPx(dp: Int): Int {
        return (dp * resources.displayMetrics.density).toInt()
    }
}


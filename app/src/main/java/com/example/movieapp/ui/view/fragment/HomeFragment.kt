package com.example.movieapp.ui.view.fragment

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.movieapp.data.models.CastMember
import com.example.movieapp.data.models.Movie
import com.example.movieapp.databinding.ActivityHomeBinding
import com.example.movieapp.ui.view.activity.ActivityDetail
import com.example.movieapp.ui.view.adapter.MovieAdapter
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONArray
import org.json.JSONObject

class HomeFragment : Fragment() {
    private var _binding: ActivityHomeBinding? = null
    private val binding get() = _binding!!

    private lateinit var popularAdapter: MovieAdapter
    private lateinit var todaysPickAdapter: MovieAdapter
    private val client = OkHttpClient()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = ActivityHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerViews()
        loadMoviesFromApi()
    }

    private fun setupRecyclerViews() {
        popularAdapter = MovieAdapter { movie -> navigateToDetail(movie) }
        binding.rvPopular.apply {
            layoutManager = LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
            adapter = popularAdapter
        }

        todaysPickAdapter = MovieAdapter { movie -> navigateToDetail(movie) }
        binding.rvTodaysPick.apply {
            layoutManager = LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
            adapter = todaysPickAdapter
        }
    }

    private fun navigateToDetail(movie: Movie) {
        val intent = Intent(requireContext(), ActivityDetail::class.java)
        val bundle = Bundle()
        bundle.putSerializable("MOVIE_DATA", movie)
        intent.putExtras(bundle)
        startActivity(intent)
    }

    private fun loadMoviesFromApi() {
        lifecycleScope.launch {
            val movies = withContext(Dispatchers.IO) {
                try {
                    val request = Request.Builder()
                        .url("https://mocki.io/v1/121aa6a0-87d3-4692-828d-eee784c870e4")
                        .build()

                    val response = client.newCall(request).execute()
                    val jsonString = response.body?.string()

                    if (jsonString != null) parseJson(jsonString) else emptyList()
                } catch (e: Exception) {
                    e.printStackTrace()
                    emptyList()
                }
            }

            if (movies.isNotEmpty()) {
                popularAdapter.submitList(movies)
                todaysPickAdapter.submitList(movies.reversed())
            }
        }
    }

    private fun parseJson(jsonString: String): List<Movie> {
        val list = mutableListOf<Movie>()
        try {
            val jsonObject = JSONObject(jsonString)
            val jsonArray = jsonObject.optJSONArray("movies") ?: JSONArray(jsonString)

            for (i in 0 until jsonArray.length()) {
                val item = jsonArray.getJSONObject(i)
                val title = item.optString("title", item.optString("name"))
                val imageUrl = item.optString("imageUrl")
                val rating = item.optString("rating").toFloatOrNull() ?: 0f
                val desc = item.optString("description", "No description")

                val castList = mutableListOf<CastMember>()
                val castArray = item.optJSONArray("cast")
                if (castArray != null) {
                    for (j in 0 until castArray.length()) {
                        val castObj = castArray.getJSONObject(j)
                        castList.add(
                            CastMember(
                                castObj.optString("name"),
                                castObj.optString("imageUrl")
                            )
                        )
                    }
                }
                list.add(Movie(title, imageUrl, rating, desc, castList))
            }
        } catch (e: Exception) {
            Log.e("HomeFragment", "Lỗi parse JSON: ${e.message}")
        }
        return list
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
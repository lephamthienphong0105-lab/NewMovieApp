package com.example.movieapp.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movieapp.data.models.Movie
import com.example.movieapp.data.repository.RetroficMovieRepository
import kotlinx.coroutines.launch

class HomeViewModel : ViewModel() {
    private val repository = RetroficMovieRepository()

    private val _movies = MutableLiveData<List<Movie>>()
    val movies: LiveData<List<Movie>> get() = _movies

    fun loadMovies() {
        viewModelScope.launch {
            val movieList = repository.fetchMovies()
            _movies.postValue(movieList)
        }
    }
}
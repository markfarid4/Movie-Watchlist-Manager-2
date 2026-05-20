package com.example.moviewatchlistmanager.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.moviewatchlistmanager.model.Movie
import com.example.moviewatchlistmanager.repository.MovieRepository

class MoviesViewModel : ViewModel() {

    private val repository = MovieRepository()

    private val _movies = MutableLiveData<List<Movie>>()
    val movies: LiveData<List<Movie>> = _movies

    init {
        loadMovies()
    }

    fun loadMovies() {
        _movies.value = repository.getAllMovies()
    }

    fun insertMovie(movie: Movie) {
        repository.insertMovie(movie)
        loadMovies()
    }

    fun updateMovie(movie: Movie) {
        repository.updateMovie(movie)
        loadMovies()
    }

    fun deleteMovie(movie: Movie) {
        repository.deleteMovie(movie)
        loadMovies()
    }

    fun validateMovie(title: String, yearText: String): String? {
        if (title.isBlank()) {
            return "Title required"
        }

        val year = yearText.toIntOrNull()
        if (year == null) {
            return "Year required"
        }

        if (year < 1900 || year > 2100) {
            return "Year must be between 1900 and 2100"
        }

        return null
    }
}

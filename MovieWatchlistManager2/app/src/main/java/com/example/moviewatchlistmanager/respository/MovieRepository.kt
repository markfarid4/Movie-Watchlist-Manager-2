package com.example.moviewatchlistmanager.repository

import com.example.moviewatchlistmanager.model.Movie

class MovieRepository {

    private val movies = mutableListOf<Movie>()

    fun getAllMovies(): List<Movie> {
        return movies
    }

    fun insertMovie(movie: Movie) {
        movies.add(movie)
    }

    fun updateMovie(movie: Movie) {
        val index = movies.indexOfFirst { it.id == movie.id }
        if (index != -1) {
            movies[index] = movie
        }
    }

    fun deleteMovie(movie: Movie) {
        movies.removeIf { it.id == movie.id }
    }
}
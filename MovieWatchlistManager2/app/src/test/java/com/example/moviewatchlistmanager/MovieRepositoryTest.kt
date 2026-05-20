package com.example.moviewatchlistmanager

import com.example.moviewatchlistmanager.model.Movie
import com.example.moviewatchlistmanager.repository.MovieRepository
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class MovieRepositoryTest {

    private lateinit var repository: MovieRepository

    @Before
    fun setup() {
        repository = MovieRepository()
    }

    @Test
    fun insertMovie_addsMovie() {
        val movie = Movie(1, "Inception", 2010, "Sci-Fi")

        repository.insertMovie(movie)

        assertEquals(1, repository.getAllMovies().size)
    }

    @Test
    fun updateMovie_changesMovie() {
        val movie = Movie(1, "Inception", 2010, "Sci-Fi")
        repository.insertMovie(movie)

        val updated = Movie(1, "Interstellar", 2014, "Sci-Fi")
        repository.updateMovie(updated)

        assertEquals("Interstellar", repository.getAllMovies()[0].title)
    }

    @Test
    fun deleteMovie_removesMovie() {
        val movie = Movie(1, "Inception", 2010, "Sci-Fi")
        repository.insertMovie(movie)

        repository.deleteMovie(movie)

        assertTrue(repository.getAllMovies().isEmpty())
    }
}
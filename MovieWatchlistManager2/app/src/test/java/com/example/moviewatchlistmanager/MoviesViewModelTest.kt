package com.example.moviewatchlistmanager

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import com.example.moviewatchlistmanager.model.Movie
import com.example.moviewatchlistmanager.viewmodel.MoviesViewModel
import org.junit.Assert.*
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class MoviesViewModelTest {

    @get:Rule
    val rule = InstantTaskExecutorRule()

    private lateinit var viewModel: MoviesViewModel

    @Before
    fun setup() {
        viewModel = MoviesViewModel()
    }

    @Test
    fun insertMovie_updatesMovieList() {
        val movie = Movie(1, "Inception", 2010, "Sci-Fi")

        viewModel.insertMovie(movie)

        assertEquals(1, viewModel.movies.value?.size)
    }

    @Test
    fun updateMovie_changesMovieTitle() {
        viewModel.insertMovie(Movie(1, "Inception", 2010, "Sci-Fi"))

        viewModel.updateMovie(Movie(1, "Interstellar", 2014, "Sci-Fi"))

        assertEquals("Interstellar", viewModel.movies.value?.get(0)?.title)
    }

    @Test
    fun deleteMovie_removesMovie() {
        val movie = Movie(1, "Inception", 2010, "Sci-Fi")
        viewModel.insertMovie(movie)

        viewModel.deleteMovie(movie)

        assertTrue(viewModel.movies.value?.isEmpty() == true)
    }

    @Test
    fun validateMovie_emptyTitle_returnsError() {
        val error = viewModel.validateMovie("", "2010")

        assertEquals("Title required", error)
    }
}
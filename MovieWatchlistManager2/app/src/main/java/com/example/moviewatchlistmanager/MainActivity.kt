package com.example.moviewatchlistmanager

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.ComponentActivity
import androidx.activity.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.moviewatchlistmanager.model.Movie
import com.example.moviewatchlistmanager.viewmodel.MoviesViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: MoviesViewModel by viewModels()
    private lateinit var adapter: MovieAdapter

    private lateinit var titleInput: EditText
    private lateinit var yearInput: EditText
    private lateinit var genreInput: EditText

    private var nextId = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        titleInput = findViewById(R.id.editTextTitle)
        yearInput = findViewById(R.id.editTextYear)
        genreInput = findViewById(R.id.editTextGenre)

        val addButton = findViewById<Button>(R.id.addButton)
        val saveButton = findViewById<Button>(R.id.saveButton)
        val deleteButton = findViewById<Button>(R.id.deleteButton)
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewMovies)

        adapter = MovieAdapter()
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        viewModel.movies.observe(this) { movies ->
            adapter.submitList(movies)
        }

        addButton.setOnClickListener {
            titleInput.text.clear()
            yearInput.text.clear()
            genreInput.text.clear()
            titleInput.requestFocus()
        }

        saveButton.setOnClickListener {
            val title = titleInput.text.toString()
            val yearText = yearInput.text.toString()
            val genre = genreInput.text.toString()

            val error = viewModel.validateMovie(title, yearText)

            if (error != null) {
                if (error.contains("Title")) {
                    titleInput.error = error
                } else {
                    yearInput.error = error
                }
                return@setOnClickListener
            }

            val movie = Movie(
                id = nextId++,
                title = title,
                year = yearText.toInt(),
                genre = genre
            )

            viewModel.insertMovie(movie)

            titleInput.text.clear()
            yearInput.text.clear()
            genreInput.text.clear()
        }

        deleteButton.setOnClickListener {
            val lastMovie = viewModel.movies.value?.lastOrNull()
            if (lastMovie != null) {
                viewModel.deleteMovie(lastMovie)
            }
        }
    }
}
package com.example.moviesx

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.moviesx.Modle.MoviesData
import com.example.moviesx.ui.MovieAppNavigation

import com.example.moviesx.ui.MovieViewModel
import com.example.moviesx.ui.theme.MoviesXTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MoviesXTheme {
                val viewModel :MovieViewModel = viewModel(factory = MovieViewModel.Factory)
                MovieAppNavigation(
                    favorite = {series_movieIds ->//
                        viewModel.favorite(series_movieIds)
                    }
                )


                }
            }
        }
    }












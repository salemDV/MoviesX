package com.example.moviesx.ui.homeScreen

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.moviesx.Modle.MoviesData


@Composable
fun MovieColumnsList(moviesData: List<MoviesData>,
                     onMovieClick: (MoviesData) -> Unit,
                     onClickfavorite : (MoviesData)->Unit,
                     favorite_m_t: Set<String>,
                     modifier: Modifier = Modifier) {
    LazyColumn (modifier = modifier) {
        items(moviesData) { movie ->
            val isFavorite =  favorite_m_t.contains(movie.id.toString())
            MovieCardColumn(
               moviesData =  movie,
                onClick = { onMovieClick(movie) },
                favorite = isFavorite,
                onClickfavorite = { onClickfavorite(movie) }

            )
        }
    }
}




//@Preview
//@Composable
//fun PreviewColumnMovie(){
//    MoviesXTheme {
//
//        MovieColumnsList(moviesData=listOf(
//            MoviesData(1,"اسم الفيلم","hgh",
//                "","2025/2/1","",
//                "",6.454),
//            MoviesData(1,"اسم الفيلم","hgh",
//                "","2025/2/1","",
//                "",6.454),
//            MoviesData(1,"اسم الفيلم","hgh",
//                "","2025/2/1","",
//                "",6.454),
//            MoviesData(1,"اسم الفيلم","hgh",
//                "","2025/2/1","",
//                "",6.454),
//
//
//            )
//
//        )
//    }
//}

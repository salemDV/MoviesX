package com.example.moviesx.ui.homeScreen

import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.moviesx.Modle.SeriesData


@Composable
fun SeriesRowsList(seriesData: List<SeriesData>,
                   onSeriesClick: (SeriesData) -> Unit,
                   onClickfavorite : (SeriesData)->Unit,
                   favorite_m_t: Set<String>,
                   modifier: Modifier = Modifier) {

    LazyRow(modifier = modifier) {
        items(seriesData) { series ->
            val isfavorite = favorite_m_t.contains(series.id.toString())

            SeriesCardRow(series, onClick = { onSeriesClick(series)},
                favorite = isfavorite,
                onClickfavorite = {onClickfavorite(series)}
                )


        }
    }
}

//@Preview
//@Composable
//fun PreviewRowMovie(){
//    MoviesXTheme {
//        MovieCardRow(moviesData = MoviesData(1,"اسم الفيلم","hgh",
//            "","2025/2/1","",
//            "",6.454),{}
//        )
//        MovieRowsList(listOf(
//            MoviesData(1,"اسم الفيلم","hgh",
//            "","2025/2/1","",
//            "",6.454),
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
//        ))
//    }
//}





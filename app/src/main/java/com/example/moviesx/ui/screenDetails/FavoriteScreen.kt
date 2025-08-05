package com.example.moviesx.ui.screenDetails

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.moviesx.Modle.MoviesData
import com.example.moviesx.Modle.SeriesData
import com.example.moviesx.R
import com.example.moviesx.ui.homeScreen.SeriesCardRow



@Composable
fun FavoriteScreen(
    onClikfavoriteSeries:(SeriesData)->Unit,
    seriesData: List<SeriesData>,
    moviesData: List<MoviesData>,
    onClikSeries:(SeriesData)->Unit,
    onClickfavoriteMovie:(MoviesData)->Unit,
    onClikMovie:(MoviesData)->Unit,

    listSeries:Set<String>

                     ){
    Column(horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top,modifier = Modifier
            .padding(top = 50.dp)
            .background(color = Color.Black)) {
        if (seriesData.isEmpty()){
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(),
                contentAlignment = Alignment.Center
            ) {

                Text("لا توجد افلام مفضلة حتى الآن", color = Color.Gray)
            }
        }else {
            FavoriteList(
                seriesData = seriesData,
                favoriteSeries = listSeries,
                onClikSeries = onClikSeries,
                onClikfavoriteSeries = { series -> onClikfavoriteSeries(series) },
                moviesData = moviesData,
                favoriteMovie = listSeries,
                onClickfavoriteMovie = {movie-> onClickfavoriteMovie(movie) },
                onClikMovie = onClikMovie,
            )
        }
    }


}


@Composable
fun FavoriteList (
    moviesData: List<MoviesData>,
    seriesData: List<SeriesData>,
    favoriteSeries: Set<String>,
    favoriteMovie: Set<String>,
    onClickfavoriteMovie:(MoviesData)->Unit,
    onClikMovie:(MoviesData)->Unit,
    onClikSeries:(SeriesData)->Unit,
    onClikfavoriteSeries:(SeriesData)->Unit,
    modifier: Modifier=Modifier,

    ){
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        items(moviesData) { movie ->
            val isFavorite =favoriteMovie.contains(movie.id.toString())

            MovieCardRow(
                onClickfavorite = { onClickfavoriteMovie(movie) },
                movieData = movie,
                onClick = {onClikMovie(movie)},
                favorite = isFavorite,
            )
//
        }

        items(seriesData){series ->
            val isFavorite = favoriteSeries.contains(series.id.toString())
            SeriesCardRow(
                seriesData = series,
                onClick = {onClikSeries(series)},
                onClickfavorite = {onClikfavoriteSeries(series)},
                favorite = isFavorite
            )
        }
    }



}


@Composable
fun MovieCardRow(
    movieData: MoviesData,
    onClick : ()->Unit,
    onClickfavorite : ()->Unit,
    favorite:Boolean,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .padding(8.dp,)
            .width(150.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor =  Color.Black),

        ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        ) {
            Box(){

                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data("https://image.tmdb.org/t/p/w500${movieData.poster_path}")
                        .crossfade(true)
                        .build(),
                    contentDescription = movieData.title,
                    contentScale = ContentScale.Crop,
                    error = painterResource(R.drawable.group_10),
                    placeholder = painterResource(R.drawable.group_10),
                    modifier = Modifier
                        .height(200.dp)
                        .fillMaxWidth()
                )
                IconButton(onClick = {onClickfavorite()}) {
                    Icon(
                        imageVector = if(favorite) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder ,
                        tint = if (favorite)Color(0xFFFFC107)else Color.White,
                        contentDescription = "favorite"
                    )
                }
            }


            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = movieData.title,
                style = MaterialTheme.typography.bodyMedium,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                color = Color.White
            )
            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "تاريخ الإصدار: ${movieData.release_date}",
                style = MaterialTheme.typography.bodySmall,
                color = Color.Gray,
                fontSize = 7.sp
            )

            // إذا كنت تريد عرض التقييم
            movieData.vote_average?.let { rating ->
                Text(
                    text = "التقييم: $rating ★",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFFFFC107),// لون النجمة
                    fontSize = 7.sp

                )
            }




        }
    }
}

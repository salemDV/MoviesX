@file:Suppress("UNREACHABLE_CODE")

package com.example.moviesx.ui.homeScreen

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.moviesx.Modle.MoviesData
import com.example.moviesx.Modle.SeriesData
import com.example.moviesx.R
import com.example.moviesx.ui.FavoriteData
import com.example.moviesx.ui.MovieUiState
import com.example.moviesx.ui.screenDetails.VideoTrailerX


@Composable
fun HomeScreen(

    onSeriesClick: (SeriesData) -> Unit,
    movieUiState: MovieUiState,
    favoriteData: FavoriteData,
    onClickfavorite : (SeriesData)->Unit,
    onClickfavoritem : (MoviesData)->Unit,
    retryAc: ()-> Unit,
    modifier: Modifier = Modifier,
    onMovieClick: (MoviesData) -> Unit,
    onClickFavoriteScreen:()->Unit
){
    val favorites =favoriteData.Favorite

    when(movieUiState){
        is MovieUiState.Loading -> LoadingScreen(modifier.fillMaxWidth())
        is MovieUiState.Success -> UiHomeScreen(
            movieUiState.Movies,
            modifier = modifier, onMovieClick = onMovieClick,
            onSeriesClick = onSeriesClick,
            seriesData = movieUiState.Series,
            listfavorite = favorites,
            onClickfavorite = { series ->onClickfavorite(series) },
            onClickfavoritem = {movie-> onClickfavoritem(movie) },
            onClickFavoriteScreen = onClickFavoriteScreen
        )
        is MovieUiState.Error -> ErrorScreen(modifier, onRetrayClick = retryAc)
        is MovieUiState.Trailer -> {
        // عرض أول فيديو من القائمة إذا وجد
        val video = movieUiState.video.firstOrNull()
        if (video != null) {
            VideoTrailerX(videoId = video.key,
                modifier = modifier, onBack = {retryAc()})
        } else {
            Text(
                "لا يوجد إعلان متوفر",
                color = Color.White,
                modifier = modifier.padding(16.dp)
            )
        }
    }

    }




}

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun UiHomeScreen(
    moviesData: List<MoviesData>,
    onMovieClick: (MoviesData) -> Unit,
    modifier: Modifier = Modifier,
    onClickfavorite : (SeriesData)->Unit,
    onClickfavoritem : (MoviesData)->Unit,
    listfavorite:Set<String>,
    seriesData: List<SeriesData>,
    onSeriesClick: (SeriesData) -> Unit,
    onClickFavoriteScreen:()->Unit

){
    Scaffold(
    topBar = { TopBarHome(onClickFavoriteScreen =onClickFavoriteScreen ) }, containerColor = Color.Black
){contentPadding->
    Column(modifier = modifier.padding(contentPadding)) {

        SeriesRowsList(
            seriesData, onSeriesClick,
            favorite_m_t = listfavorite,
            onClickfavorite = {series -> onClickfavorite(series)}

        )
           TredingView(modifier=modifier,)
            MovieColumnsList(moviesData,onMovieClick,
                favorite_m_t = listfavorite,
                onClickfavorite = {movie -> onClickfavoritem(movie)}

            )


        }

    }


}


@Composable
fun ErrorScreen(modifier: Modifier =Modifier, onRetrayClick:()->Unit){
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black), // تملأ الشاشة
        contentAlignment = Alignment.Center // المؤشر في المنتصف
    ) {
        Column(modifier = modifier,

            verticalArrangement = Arrangement.Center) {

            Text(stringResource(R.string.loading_failed),
                color = Color.White,modifier = modifier
            )

            Button(
                onRetrayClick,
                colors =
                    ButtonDefaults.buttonColors(Color.White),
                modifier = modifier.padding(16.dp, vertical = 8.dp)
            )
            {
                Text(
                    stringResource(R.string.retry),
                    color = Color.Black,
                )
            }
        }
    }
}
@Composable
fun LoadingScreen(modifier: Modifier =Modifier){

    var loading by remember { mutableStateOf(true) }

    if (!loading) return
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator(
            modifier = Modifier.size(30.dp),
            color = MaterialTheme.colorScheme.onTertiary,
            trackColor = MaterialTheme.colorScheme.scrim,
        )
    }
}




@Composable
fun TredingView(modifier: Modifier = Modifier){

    Row (modifier = modifier
        .fillMaxWidth()
        .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween){
        Text(stringResource(R.string.treding),
            style = MaterialTheme.typography.titleSmall,
            color = Color.White,

            )
        Text(stringResource(R.string.view),
            style = MaterialTheme.typography.bodySmall,
            color = Color(0xFFD3A945),
            fontSize = 13.sp,
            modifier = modifier.padding(end = 10.dp)
        )

    }
}


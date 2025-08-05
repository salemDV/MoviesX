package com.example.moviesx.ui

import MoviesDataRepository
import android.annotation.SuppressLint
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import coil.network.HttpException
import com.example.moviesx.Modle.CastMember
import com.example.moviesx.Modle.MoviesData
import com.example.moviesx.Modle.SeriesData
import com.example.moviesx.Modle.VidesData
import com.example.moviesx.Modle.VidesSeries
import com.example.moviesx.MovieApplication
import com.example.moviesx.data.Favorite_M_T
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.io.IOException


sealed interface MovieUiState{
    data class Success(val Movies : List<MoviesData>, val Series : List<SeriesData>):MovieUiState
    data class Trailer(val video : List<VidesData>,val videoS : List<VidesSeries> ):MovieUiState

    object Loading: MovieUiState
    object Error :MovieUiState
}

class MovieViewModel(
    val movieDataRepository: MoviesDataRepository,
    val favoriteMT: Favorite_M_T

):ViewModel() {


      var favorteUistate: StateFlow<FavoriteData> =
          favoriteMT.favoriteMoviesSeries.map { favorite ->
          FavoriteData(favorite)
      }.stateIn(
          scope =viewModelScope ,
          initialValue = FavoriteData(emptySet()) ,
          started = SharingStarted.WhileSubscribed(5000)
      )
    fun favorite(movie_sseriesId:String){
        viewModelScope.launch {
            favoriteMT.favorite(movie_sseriesId)
        }
    }



    var movieState :   MovieUiState by mutableStateOf(MovieUiState.Loading)
        private set



    init {getMovies_Tv()}

    var castList by mutableStateOf<List<CastMember>>(emptyList())
        private set

    var castMap by mutableStateOf<Map<Int, List<CastMember>>>(emptyMap())
        private set

    @SuppressLint("SuspiciousIndentation")
    fun getMovieCast(movieId: Int){

        if (castMap.containsKey(movieId) ) return
            viewModelScope.launch {
                try {
                    val cast = movieDataRepository.getMovieCast(movieId)
                    castMap = castMap + (movieId to cast)
                } catch (e: Exception) {
                    MovieUiState.Error
                    castList = emptyList()
                }
            }
    }
    fun getSeriesCast(seriesId: Int){
        if (castMap.containsKey(seriesId)) return
        viewModelScope.launch {
            try {
                val cast = movieDataRepository.getSeriesCast(seriesId)
                castMap = castMap + (seriesId to cast)
            } catch (e: Exception) {
                MovieUiState.Error
                castList = emptyList()
            }
        }
    }







    var videoKey by mutableStateOf<String?>(null)
        private set

    fun getMovieTrailer(movieId: Int) {
        viewModelScope.launch {
            try {

                val videos = movieDataRepository.getVideo(movieId)
                videoKey = videos.firstOrNull()?.key // تأكد من استخراج المفتاح
            } catch (e: Exception) {
                videoKey = null
            }
        }
    }
    fun getSeriesTrailer(seriesId: Int) {
        viewModelScope.launch {
            try {
                val video = movieDataRepository.getSeriesVideos(seriesId)
                videoKey = video.firstOrNull()?.key // تأكد من استخراج المفتاح
            } catch (e: Exception) {
                videoKey = null
            }
        }
    }




    fun getMovies_Tv(){
        viewModelScope.launch {
            movieState = MovieUiState.Loading
            movieState = try {
                MovieUiState.Success(Movies =  movieDataRepository.getMovie(),
                    Series = movieDataRepository.getSeries())
            }catch (e:IOException){
                MovieUiState.Error
            }catch (e:HttpException){
                MovieUiState.Error
            }

        }
    }



    companion object{
        val Factory : ViewModelProvider.Factory = viewModelFactory {

            initializer{
                val application = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as MovieApplication)

                val movieDataRepository =application.container.moviesDataRepository
                MovieViewModel(movieDataRepository = movieDataRepository, favoriteMT = application.favorite_M_T)
            }
        }
    }


}

data class FavoriteData(
    val Favorite: Set<String>,
    val Favorite_m_t: String=
        if(Favorite.isNotEmpty())"favorite"
    else "Not favorite"

)
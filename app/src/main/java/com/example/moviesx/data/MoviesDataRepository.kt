import com.example.moviesx.Modle.CastMember
import com.example.moviesx.Modle.MoviesData
import com.example.moviesx.Modle.SeriesData
import com.example.moviesx.Modle.VidesData
import com.example.moviesx.Modle.VidesSeries


interface  MoviesDataRepository{

    suspend fun getSeries():List<SeriesData>
    suspend fun getSeriesVideos(seriesId: Int):List<VidesSeries>
    suspend fun getVideo(movieId:Int):List<VidesData>
    suspend fun getMovie():List<MoviesData>
    suspend fun getSeriesCast(seriesId: Int): List<CastMember>
    suspend fun getMovieCast(movieId: Int): List<CastMember>

}

 private val apiKey = "19a2e935fea764060555b0ab81f65f29"

class NetworkMovieRepository(val movieApiService: MovieApiService ):MoviesDataRepository {





    override suspend fun getVideo(movieId: Int): List<VidesData> {

        val responseV = movieApiService.getVideos(
            movieId = movieId,
            apiKey = apiKey,
            language ="en-US"
        )
        return responseV.results

    }



    override suspend fun getMovie(): List<MoviesData> {
        val response = movieApiService.getMovie(
            apiKey = apiKey,
            language ="en-US" ,
            page = 1
        )
        return response.results
    }

    override suspend fun getSeriesCast(seriesId: Int): List<CastMember> {
       val responseCS =movieApiService.getSeriesCast(
           seriesId = seriesId,
           apiKey = apiKey,
           language = "en-US"
       )
        return responseCS.cast

    }

    override suspend fun getMovieCast(movieId: Int): List<CastMember> {
       val responseCM = movieApiService.getMovieCast(
           movieId = movieId,
           apiKey = apiKey,
           language = "en-US"
       )
        return responseCM.cast

    }


    override suspend fun getSeries():List<SeriesData> {
        val responseS = movieApiService.getSeries(
            apiKey = apiKey,
            language ="en-US" ,
            page = 1
        )
        return responseS.results
    }

    override suspend fun getSeriesVideos(seriesId: Int):List<VidesSeries> {
        val responseSV = movieApiService.getSeriesVideos(
            seriesId = seriesId,
            apiKey = apiKey,
            language ="en-US" ,

        )
        return responseSV.results
    }

}
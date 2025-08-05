import com.example.moviesx.Modle.CreditsResponse
import com.example.moviesx.Modle.MoviesApiResponse
import com.example.moviesx.Modle.SeriesApiResponse
import com.example.moviesx.Modle.VideoApiResponseMovie
import com.example.moviesx.Modle.VideoApiResponseSeries
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface MovieApiService {

    @GET("movie/{tv_id}/credits")
    suspend fun getSeriesCast(
        @Path("tv_id")seriesId:Int,
        @Query("api_key") apiKey: String,
        @Query("language") language: String = "en-US"

    ): CreditsResponse

    @GET("movie/{movie_id}/credits")
    suspend fun getMovieCast(
        @Path("movie_id")movieId:Int,
        @Query("api_key") apiKey: String,
        @Query("language") language: String = "en-US"

    ):CreditsResponse


    @GET("movie/{movie_id}/videos")
    suspend fun getVideos(
        @Path("movie_id") movieId: Int,
        @Query("api_key") apiKey: String,
        @Query("language") language: String = "en-US"
    ): VideoApiResponseMovie

    @GET("trending/movie/day")
  suspend fun getMovie(
      @Query("api_key") apiKey: String,
      @Query("language") language: String = "en-US",
      @Query("page") page: Int = 1
  ):MoviesApiResponse



    @GET("tv/{tv_id}/videos")
    suspend fun getSeriesVideos(
        @Path("tv_id") seriesId: Int,
        @Query("api_key") apiKey: String,
        @Query("language") language: String = "en-US"
    ): VideoApiResponseSeries

    @GET("trending/tv/day")
    suspend fun getSeries(
        @Query("api_key") apiKey: String,
        @Query("language") language: String = "en-US",
        @Query("page") page: Int = 1
    ): SeriesApiResponse


}


//interface MovieApiService {
//
//
//    @GET("tv/{tv_id}/videos")
//    suspend fun getVideos(
//        @Path("tv_id") movieId: Int,
//        @Query("api_key") apiKey: String,
//        @Query("language") language: String = "en-US"
//    ): VideoApiResponse
//
//    @GET("trending/tv/day")
//    suspend fun getMovie(
//        @Query("api_key") apiKey: String,
//        @Query("language") language: String = "en-US",
//        @Query("page") page: Int = 1
//    ):MoviesApiResponse
//}
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit

interface AppContainer {
     val moviesDataRepository : MoviesDataRepository
 }


 class DefaultAppContainer : AppContainer {
     private val url = "https://api.themoviedb.org/3/"

     val json = Json {
         ignoreUnknownKeys = true // مهم لتجاهل الحقول غير المعروفة في JSON
     }
     val retrofit : Retrofit = Retrofit.Builder()
         .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
         .baseUrl(url)
         .build()
     private val retrofitService : MovieApiService by lazy {
         retrofit.create(MovieApiService::class.java)
     }


     override val moviesDataRepository: MoviesDataRepository by lazy {
         NetworkMovieRepository(retrofitService)
     }

 }
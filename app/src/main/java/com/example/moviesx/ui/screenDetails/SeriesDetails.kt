import android.annotation.SuppressLint
import android.webkit.WebView
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.moviesx.Modle.CastMember
import com.example.moviesx.Modle.MoviesData
import com.example.moviesx.Modle.SeriesData
import com.example.moviesx.R
import com.example.moviesx.ui.MovieUiState
import com.example.moviesx.ui.MovieViewModel
import com.example.moviesx.ui.screenDetails.CastRowsList
import com.example.moviesx.ui.screenDetails.TopBarDetails

@Composable
fun DetailsSeriesScreen(
    series: SeriesData,
    viewModel: MovieViewModel,
    onBack: () -> Unit,
    cast: List<CastMember>

) {
    LaunchedEffect(series.id) {
        viewModel.getMovieTrailer(series.id)
    }
    val videokey = viewModel.videoKey


    DetailsSeries(
        seriesData = series,
        onBack = onBack,
        onStartTrailer = {
            viewModel.getSeriesTrailer(
                series.id
                    //?: return@DetailsSeries
                          )

        },
        cast = cast,
        videoKey = videokey

    )


}

@SuppressLint("SetJavaScriptEnabled")
@Composable
fun DetailsSeries(
    modifier: Modifier = Modifier,
    onStartTrailer: () -> Unit,
    onBack: () -> Unit,
    seriesData:SeriesData ,
    cast: List<CastMember>,
    videoKey:String?


) {
    Scaffold(
        topBar = { TopBarDetails(modifier = modifier, onBack = onBack) },
        containerColor = Color.Black
    ) { contentPadding ->

        Column(
            verticalArrangement = Arrangement.Bottom,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = modifier
                .padding(contentPadding)
                .fillMaxSize()
                .background(Color.Black)
                .verticalScroll(rememberScrollState())
        ) {
            Box {
                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data("https://image.tmdb.org/t/p/w500${seriesData.backdrop_path}")
                        .crossfade(true)
                        .build(),
                    contentDescription = seriesData.name,
                    contentScale = ContentScale.Crop,
                    error = painterResource(R.drawable.group_10),
                    placeholder = painterResource(R.drawable.group_10),
                    modifier = Modifier
                        .width(360.dp)
                        .height(280.dp)
                        .clip(RoundedCornerShape(8.dp))
                )
                seriesData.name?.let { name ->
                    Text(
                        name,
                        color = Color.White,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(top = 270.dp, start = 10.dp)
                    )
                }
            }

            Card(
                modifier = Modifier.height(1000.dp).width(400.dp),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(Color.Black)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.End,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Button(
                        onClick = onStartTrailer,
                        shape = RoundedCornerShape(22.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFF3D699)
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Filled.PlayArrow,
                            tint = Color.Black,
                            contentDescription = stringResource(R.string.watch),
                            modifier = Modifier.size(34.dp)
                        )
                        Text(
                            stringResource(R.string.watch),
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )
                    }
                }

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(Color.Black, Color.White.copy(alpha = 0.6f))
                            )
                        )
                        .padding(16.dp)
                ) {
                    Column(
                        horizontalAlignment = Alignment.End,
                        verticalArrangement = Arrangement.SpaceAround
                    ) {
                        seriesData.vote_average?.let { rating ->
                            Text(
                                text = "التقييم: $rating ★",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFFFFC107),
                                fontSize = 9.sp
                            )
                        }

                        seriesData.first_air_date?.let { date ->
                            Text(
                                date,
                                color = Color.White,
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp
                            )
                        }

                        Row(
                            horizontalArrangement = Arrangement.Start,
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                "Story",
                                color = Color(0xFFF3D699),
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(8.dp)
                            )
                        }

                        Text(
                            seriesData.overview,
                            color = Color.White,
                            modifier = Modifier.padding(8.dp)
                        )

                        Spacer(modifier = Modifier.height(35.dp))
                        Divider(color = Color(0xFFE1BA81), modifier = Modifier.fillMaxWidth())



                        CastRowsList(cast = cast)
                        Spacer(modifier = Modifier.height(36.dp))
                        AndroidView(
                            factory = { context ->
                                WebView(context).apply {
                                    settings.javaScriptEnabled = true
                                  //  loadUrl("https://www.youtube.com/embed/$videoKey")
                                }
                            },
                            update = { webView ->
                                videoKey?.let {
                                    webView.loadUrl("https://www.youtube.com/embed/$it")
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(200.dp)
                                .padding(3.dp)
                                .clip(RoundedCornerShape(12.dp))
                        )
                    }
                }
            }


            //  نافذة الفيديو المنبثقة
            //\   if (showTrailer && trailerVideoId.isNotEmpty()) {


//                        VideoTrailerX(
//                            videoId = trailerVideoId,
//                            modifier = Modifier.fillMaxSize(),
//                            onBack ={
//                                onBack()
//                            },
//                        )



            // }
        }
    }
}
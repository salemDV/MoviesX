package com.example.moviesx.ui.homeScreen


import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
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
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.moviesx.Modle.MoviesData
import com.example.moviesx.Modle.SeriesData
import com.example.moviesx.R





@Composable
fun MovieCardColumn(
    moviesData: MoviesData,
    onClick : ()->Unit,
    onClickfavorite : ()->Unit,
    favorite:Boolean,

    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .padding(8.dp).clickable {onClick() },

        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor =  Color.Black),

    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        ) {
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data("https://image.tmdb.org/t/p/w500${moviesData.poster_path}")
                    .crossfade(true)
                    .build(),
                contentDescription = moviesData.title,
                contentScale = ContentScale.Crop,
                error = painterResource(R.drawable.group_9),
                placeholder = painterResource(R.drawable.group_10),
                modifier = Modifier
                    .width(100.dp)
                    .height(150.dp)
                    .clip(RoundedCornerShape(8.dp))
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column ( verticalArrangement = Arrangement.SpaceEvenly,
                modifier = Modifier.weight(1f).fillMaxHeight()
                    .padding(top = 4.dp)
            ){

                Text(
                    text = moviesData.title,
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis,
                    color = Color.White
                )
                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "تاريخ الإصدار: ${moviesData.release_date}",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray,
                    fontSize = 7.sp
                )

                moviesData.vote_count?.let { vote->

                    Text(
                        text = "الاصوات: $vote ",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White,// لون النجمة
                        fontSize = 7.sp

                    )
                }

                // إذا كنت تريد عرض التقييم
                moviesData.vote_average?.let { rating ->
                    Text(
                        text = "التقييم: $rating ★",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFFFFC107),// لون النجمة
                        fontSize = 7.sp

                    )

                }




            }
            IconButton(onClick = {  onClickfavorite()}) {
                Icon(
                   imageVector = if(favorite)Icons.Filled.Favorite else Icons.Filled.FavoriteBorder ,
                    tint = if (favorite)Color(0xFFFFC107)else Color.White,
                    contentDescription = "favorite"
                )
            }
        }
    }

}







@Composable
fun SeriesCardRow(
    seriesData: SeriesData,
    onClick : ()->Unit,
    onClickfavorite : ()->Unit,
    favorite:Boolean,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .padding(8.dp, )
            .width(150.dp).clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors =CardDefaults.cardColors(containerColor =  Color.Black),

    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        ) {
            Box(){

                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data("https://image.tmdb.org/t/p/w500${seriesData.poster_path}")
                        .crossfade(true)
                        .build(),
                    contentDescription = seriesData.name,
                    contentScale = ContentScale.Crop,
                    error = painterResource(R.drawable.group_10),
                    placeholder = painterResource(R.drawable.group_10),
                    modifier = Modifier
                        .height(200.dp)
                        .fillMaxWidth()
                )
                IconButton(onClick = {onClickfavorite()}) {
                    Icon(
                        imageVector = if(favorite)Icons.Filled.Favorite else Icons.Filled.FavoriteBorder ,
                        tint = if (favorite)Color(0xFFFFC107)else Color.White,
                        contentDescription = "favorite"
                    )
                }
            }


            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = seriesData.name,
                style = MaterialTheme.typography.bodyMedium,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                color = Color.Green
            )
            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "تاريخ الإصدار: ${seriesData.first_air_date}",
                style = MaterialTheme.typography.bodySmall,
                color = Color.Gray,
                fontSize = 7.sp
            )

            // إذا كنت تريد عرض التقييم
            seriesData.vote_average?.let { rating ->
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

//@Preview
//@Composable
//fun PreviewCardMovie(){
//    MoviesXTheme {
//        MovieCardRow(moviesData = MoviesData(1,"اسم الفيلم","hgh",
//            "","2025/2/1","",
//            "",6.454),{}
//        )
//    }
//}


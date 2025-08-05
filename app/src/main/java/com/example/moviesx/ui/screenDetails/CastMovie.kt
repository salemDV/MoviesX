package com.example.moviesx.ui.screenDetails

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.moviesx.Modle.CastMember
import com.example.moviesx.R


@Composable
fun CastRowsList(cast: List<CastMember>, modifier: Modifier = Modifier) {
    LazyRow(modifier = modifier) {
        items(cast) { cast ->

            CastMovie_Tv(cast = cast)

                   }
    }
}



@Composable
fun CastMovie_Tv(modifier: Modifier=Modifier, cast:CastMember){
    Column (modifier = Modifier.padding(vertical = 8.dp,).padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
        ){
//        Image(
//            painter = painterResource(R.drawable.group_10), // استبدل باسم صورتك
//            contentDescription = null,
//            modifier = Modifier
//                //.padding(vertical = 8.dp)
//                 .clip(RoundedCornerShape(33.dp)),
//            contentScale = ContentScale.Crop,
//
//            )
        AsyncImage(
            model = ImageRequest.Builder(LocalContext.current)
                .data("https://image.tmdb.org/t/p/w500${cast.profile_path}")
                .crossfade(true)
                .build(),
            contentDescription = cast.name,
            contentScale =ContentScale.Crop,
            error = painterResource(R.drawable.group_9) ,
            placeholder = painterResource(R.drawable.group_10) ,
            modifier = modifier.size(100.dp)
                .clip(RoundedCornerShape(50.dp))


        )


        Text( cast.name,
            style = MaterialTheme.typography.bodyMedium,
            color = Color.Black,
            fontSize = 13.sp
            )
        Text(cast.character,
            style = MaterialTheme.typography.titleLarge,
            color = Color.Black,
            fontSize = 9.sp)
    }


}

@Preview
@Composable
fun PreviewCastMovie(){

   // CastRowsList(listOf("name","name","name","name","name","name","name","name","name","name","name","name",))
    //CastMovie()
}
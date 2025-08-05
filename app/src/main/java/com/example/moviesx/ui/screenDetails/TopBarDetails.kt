package com.example.moviesx.ui.screenDetails

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.moviesx.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBarDetails(modifier: Modifier =Modifier,
                  onBack: () -> Unit,
) {
    CenterAlignedTopAppBar(
        colors = TopAppBarDefaults.largeTopAppBarColors(
            containerColor = Color.Black,
        ),
        title = {
            Row(horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = modifier.fillMaxWidth()) {

//                Icon(imageVector = Icons.Filled.FavoriteBorder,
//                    tint = Color(0xFFFFC107),
//                    contentDescription = stringResource(R.string.Back),
//                    modifier = modifier.size(25.dp).clickable {  }
//                )


                Icon(imageVector = Icons.Filled.KeyboardArrowLeft,
                    tint = Color(0xFFF3D699),
                    contentDescription = stringResource(R.string.Back),
                    modifier = modifier.size(34.dp).clickable { onBack() }
                )
                Text(text = stringResource(R.string.name_app),
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    style = MaterialTheme.typography. headlineLarge,
                    modifier = modifier.padding(16.dp, )
                )

            }

        },

        )

}
@Preview
@Composable
fun PreviewTopBarHome(){
    TopBarDetails(onBack = {})
}

@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.moviesx.ui.homeScreen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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

@Composable
fun TopBarHome(modifier: Modifier =Modifier,onClickFavoriteScreen:()->Unit) {
    CenterAlignedTopAppBar(
        colors = TopAppBarDefaults.largeTopAppBarColors(
            containerColor = Color.Black,
            titleContentColor = Color.White
        ),
        title = {
            Row(horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = modifier.fillMaxWidth()) {

//                Card(colors = CardColors(
//                    containerColor = Color(0x80FFFFFF),
//                    contentColor = Color(0x80FFFFFF),
//                    disabledContainerColor = Color(0x80FFFFFF),
//                    disabledContentColor = Color(0x80FFFFFF)
//                ),
//                    shape = RoundedCornerShape(8.dp),
//                    modifier = Modifier.size(34.dp)
//
//                ) {}
                    IconButton(onClick = onClickFavoriteScreen) {
                    Icon(
                        imageVector = Icons.Filled.FavoriteBorder,
                        tint = Color(0xFFFFC107),
                        contentDescription = "Favorite",
                        modifier = Modifier.size(35.dp).padding()
                    )}


                Text(text = stringResource(R.string.name_app),
                    fontWeight = FontWeight.Bold,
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

}
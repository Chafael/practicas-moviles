package com.proyect.mynavegation.presentation.views

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DetailsContent(paddingValies: PaddingValues){
    Column(
        Modifier = Modifier
            .padding(paddingValies)
            .padding(all=10.dp)
    )   {
        Box(
            modifier = Modifier
                .size(size=70.dp)
                .background(Color.White, CircleShape)
                .wrapContentSize(Aligment.Center)

        ){

        }
    }
}
package com.example.compose1.screens

import com.example.compose1.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.sharp.Alarm
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.room.util.TableInfo

@Composable
fun testingUiScreen() {

    Column(modifier = Modifier
        .fillMaxSize()) {

        Column(modifier = Modifier
            .size(500.dp).padding(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center) {


            Box(modifier = Modifier
                .fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {

                Text(
                    text = "Game Over"
                )
//        Row(
//            modifier = Modifier.fillMaxSize(),
//            horizontalArrangement = Arrangement.Center,
//            verticalAlignment = Alignment.CenterVertically
//        ) {
                imageDisplay(
                    modifier = Modifier
//              .align(Alignment.CenterVertically)
                )
                imageDisplay()
                imageDisplay()

            }
        }
    }


//        Column(modifier = Modifier.fillMaxSize(),
//            verticalArrangement = Arrangement.SpaceBetween,
//            horizontalAlignment = Alignment.CenterHorizontally) {
//            imageDisplay(modifier = Modifier
////                .align(Alignment.End)
//            )
//            imageDisplay(modifier = Modifier
////                .align(Alignment.CenterHorizontally)
//            )
//            imageDisplay()
//        }

//    }
}


@Composable
fun imageDisplay(modifier: Modifier = Modifier) {
    Image(
        painter = painterResource(R.drawable.ic_welcome),
        contentDescription = "image",
        modifier = modifier.size(50.dp),

    )

}

@Preview
@Composable
fun previewUi(){
    testingUiScreen()
}
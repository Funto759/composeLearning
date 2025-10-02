package com.example.compose1.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmarks
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.motionEventSpy
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.compose1.data.Message
import com.example.compose1.data.provideMessage

@Composable
fun TestScreen(list: List<Message> = provideMessage(),
//               padding : PaddingValues
) {

    Scaffold (
        bottomBar = {
            BottomAppBar(
                actions = {
                    IconButton(onClick = {}) {
                        Icon(Icons.Filled.Home, contentDescription = "Localized description")
                    }
                    IconButton(onClick = {}) {
                        Icon(Icons.Filled.Bookmarks, contentDescription = "Localized description")
                    }
                    IconButton(onClick = {}) {
                        Icon(Icons.Filled.Settings, contentDescription = "Localized description")
                    }
                    IconButton(onClick = {}) {
                        Icon(Icons.Filled.Person, contentDescription = "Localized description")
                    }
                }
                ,
                floatingActionButton = {
                    FloatingActionButton(onClick = {}) {
                        Icon(Icons.Filled.Favorite, contentDescription = "Localized description")
                    }
                }
            )
        }
    ){ padding ->

        Column(modifier = Modifier.fillMaxSize()
            .padding(padding)
            ,
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally) {
            LazyColumn {
                items(list){
                    listItems(it)
                }
            }
        }

    }



}


@Composable
fun listItems(message: Message){

    var isExpandable by rememberSaveable { mutableStateOf(false) }

    val surfaceColor by animateColorAsState(
        if (isExpandable) Color.Green else MaterialTheme.colorScheme.background,
    )

    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp).border(1.dp, MaterialTheme.colorScheme.primary)
        .clickable{
            isExpandable = !isExpandable
        }) {
        AsyncImage(
            model = message.image,
            contentDescription = message.title,
            alignment = Alignment.Center,
            modifier = Modifier.size(80.dp)
                .clip(CircleShape)
        )


        Spacer(modifier = Modifier.width(5.dp))

        Column(verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
            Text(text = message.title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary,
                textAlign = TextAlign.Center)

            Spacer(modifier = Modifier.height(4.dp))

            Surface(
                shape = MaterialTheme.shapes.medium,
                shadowElevation = 1.dp,
                color = surfaceColor,
                modifier = Modifier.animateContentSize().padding(4.dp)
            ) {

                Text(
                    text = message.message,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.primary,
                    maxLines = if (isExpandable) Int.MAX_VALUE else 1,
                    modifier = Modifier.padding(5.dp)
                )

            }

        }

    }
}


@Preview
@Composable
fun preview(){
    TestScreen()
}
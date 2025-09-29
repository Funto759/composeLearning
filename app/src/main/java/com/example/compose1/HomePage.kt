package com.example.compose1

import android.graphics.drawable.shapes.Shape
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage


@Composable
fun HomePage(navController: NavController, name : String, paddingValues: PaddingValues){

    Column(modifier = Modifier.padding(paddingValues)) {
        listLazyColumn()
    }

}

@Composable
fun listLazyColumn(modifier: Modifier = Modifier) {
    val personList = listOf(
        Person(
            name = "John Smith",
            image = "https://i.pravatar.cc/150?img=1",
            id = 1
        ),
        Person(
            name = "Sarah Johnson",
            image = "https://i.pravatar.cc/150?img=2",
            id = 2
        ),
        Person(
            name = "Michael Chen",
            image = "https://i.pravatar.cc/150?img=3",
            id = 3
        ),
        Person(
            name = "Emma Williams",
            image = "https://i.pravatar.cc/150?img=4",
            id = 4
        ),
        Person(
            name = "David Martinez",
            image = "https://i.pravatar.cc/150?img=5",
            id = 5
        ),
        Person(
            name = "Olivia Brown",
            image = "https://i.pravatar.cc/150?img=6",
            id = 6
        ),
        Person(
            name = "James Wilson",
            image = "https://i.pravatar.cc/150?img=7",
            id = 7
        ),
        Person(
            name = "Sophia Davis",
            image = "https://i.pravatar.cc/150?img=8",
            id = 8
        ),
        Person(
            name = "Robert Taylor",
            image = "https://i.pravatar.cc/150?img=9",
            id = 9
        ),
        Person(
            name = "Ava Anderson",
            image = "https://i.pravatar.cc/150?img=10",
            id = 10
        )
    )


   LazyColumn(content = {
       itemsIndexed(personList, itemContent = {index,item ->
           textItem(item)
       })
   },)
}

@Composable
fun textItem(item : Person) {
    Row(horizontalArrangement = Arrangement.Start, verticalAlignment = Alignment.CenterVertically, modifier =
        Modifier.fillMaxWidth().padding(6.dp).clickable{

        }) {
        AsyncImage(
            model = item.image,
            contentDescription = item.name,
            modifier = Modifier.weight(1f)
                .clip(CircleShape)

        )
        Column(modifier = Modifier.weight(2f)) {
            Text(text = item.name, textAlign = TextAlign.Start)
        }

    }

}
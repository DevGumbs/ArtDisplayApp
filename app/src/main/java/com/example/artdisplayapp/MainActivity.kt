package com.example.artdisplayapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.artdisplayapp.ui.theme.ArtDisplayAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArtDisplayAppTheme {
                DisplayArt()
            }
        }
    }
}

@Composable
fun DisplayBuilder() {
    var currentImg by remember { mutableStateOf(1) }

    fun nextImage() {
        if (currentImg < 5) {
            currentImg++
        }
    }

    fun prevImage() {
        if (currentImg > 1) {
            currentImg--
        }
    }

    val imageResource = when (currentImg) {
        1 -> R.drawable.img1
        2 -> R.drawable.img2
        3 -> R.drawable.img3
        4 -> R.drawable.img4
        5 -> R.drawable.img5
        else -> R.drawable.img1
    }

    val textDescriptionResource = when (currentImg) {
        1 -> R.string.description1
        2 -> R.string.description2
        3 -> R.string.description3
        4 -> R.string.description4
        5 -> R.string.description5
        else -> R.string.description1
    }

    val textDetailsResource = when (currentImg) {
        1 -> R.string.detail1
        2 -> R.string.detail2
        3 -> R.string.detail3
        4 -> R.string.detail4
        5 -> R.string.detail5
        else -> R.string.detail1
    }
    Column(
        modifier = Modifier.fillMaxHeight(),
        verticalArrangement = Arrangement.Center)
    {
    //IMAGE ROW
        Row (
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .shadow(
                        elevation = 8.dp,
                        shape = RoundedCornerShape(8.dp),
                        ambientColor = Color.Black.copy(alpha = 0.3f)
                    )
                    .size(300.dp)
                    .background(Color.White)
                    .border(width = 4.dp, color = Color.White)
                    .padding(20.dp),
                contentAlignment = Alignment.Center
            ){
                Image(
                    painter = painterResource(imageResource),
                    contentDescription = "Orange Flower",
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
        Spacer(modifier = Modifier.height(25.dp))
    //TEXT ROW
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            Column (
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .background(color = Color.LightGray)
                    .border(1.dp, color= Color.LightGray)
                    .padding(12.dp)

            ) {
                Text(
                    text = stringResource(textDescriptionResource),
                    textAlign = TextAlign.Center,
                    fontSize = 30.sp
                )
                Spacer(modifier = Modifier.height(15.dp))
                Text(
                    text = stringResource(textDetailsResource),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    //BUTTON ROW
        Column (
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                Button(
                    onClick = { prevImage() },
                    modifier = Modifier.weight(1f),
                    enabled = currentImg > 1
                ) {
                    Text("Previous")
                }
                Spacer(modifier = Modifier.width(24.dp))
                Button(
                    onClick = { nextImage() },
                    modifier = Modifier.weight(1f),
                    enabled = currentImg < 5
                ) {
                    Text("Next")
                }
            }
            Text(
                text = "$currentImg of 5",
                fontSize = 12.sp
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DisplayArt() {
    DisplayBuilder()
}
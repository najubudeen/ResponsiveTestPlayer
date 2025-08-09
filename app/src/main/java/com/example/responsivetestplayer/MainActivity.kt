package com.example.responsivetestplayer

import android.media.MediaPlayer
import android.os.Bundle
import android.widget.SeekBar
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.responsivetestplayer.ui.RememberWindowInfo
import com.example.responsivetestplayer.ui.WindowInfo
import com.example.responsivetestplayer.ui.theme.ResponsiveTestPlayerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ResponsiveTestPlayerTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MainScreen()
                }
            }
        }
    }
}

@Composable
fun MainScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val windowInfo = RememberWindowInfo()

    val first = Color(0xFFFBE4D8)
    val second = Color(0xFF854F6C)
    val third = Color(0xFF3E2A58)
    val fourth = Color(0xFF2B124C)

    val bgMidCOntainer = Color(0xFF824D6A)
    var sliderPosition by remember { mutableStateOf(0f) }
    val mediaPlayer: MediaPlayer = MediaPlayer() // Initialize your MediaPlayer here
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        first,
                        second,
                        third,
                        fourth
                    )
                )
            )
            .padding(30.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(

            modifier = modifier
                .clip(shape = RoundedCornerShape(10.dp))
                .background(bgMidCOntainer)
                .padding(10.dp)
        ) {
            if (windowInfo.screenWidthInfo is WindowInfo.WindowType.Compact) {
                PortraitScreen(modifier, sliderPosition, mediaPlayer)
            }else{
                LandscapeScreen(modifier, sliderPosition, mediaPlayer)
            }
        }
    }
}

@Composable
private fun PortraitScreen(
    modifier: Modifier,
    sliderPosition: Float,
    mediaPlayer: MediaPlayer
) {
    var sliderPosition1 = sliderPosition
    Column {
        Image(
            painterResource(id = R.drawable.recording),
            contentDescription = null
        )
        Spacer(modifier = modifier.height(10.dp))
    }
    Column {
        Slider(
            value = sliderPosition1,
            onValueChange = { newValue ->
                sliderPosition1 = newValue
                mediaPlayer.seekTo(sliderPosition1.toInt())
            },
            valueRange = 0f..mediaPlayer.duration.toFloat(),
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp)
        )
    }
}
@Composable
private fun LandscapeScreen(
    modifier: Modifier,
    sliderPosition: Float,
    mediaPlayer: MediaPlayer
) {
    var sliderPosition1 = sliderPosition
    Row {
        Slider(
            value = sliderPosition1,
            onValueChange = { newValue ->
                sliderPosition1 = newValue
                mediaPlayer.seekTo(sliderPosition1.toInt())
            },
            valueRange = 0f..mediaPlayer.duration.toFloat(),
            modifier = Modifier
                .fillMaxWidth(0.3f)
                .padding(vertical = 16.dp)
        )
        Image(
            painterResource(id = R.drawable.recording),
            contentDescription = null,
            Modifier.fillMaxWidth(0.5f)
        )
    }

}

@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    ResponsiveTestPlayerTheme {
        MainScreen()
    }
}
package com.example.project2pianotile

import android.graphics.drawable.shapes.RoundRectShape
import android.media.MediaPlayer
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.Space
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.snapping.SnapPosition
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.selection.LocalTextSelectionColors
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.layout.layout
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlinx.coroutines.time.delay
import java.util.Timer
import kotlin.concurrent.timer
import androidx.compose.material3.AlertDialog

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            rollingScreen()
        }
    }

}

@Composable
fun onPress_algorithm(){

}

@Composable
fun rollingScreenHorizontal(){

}

@Composable
fun rollingScreen(){
    var millisLeft by remember { mutableStateOf(10000L) }
    var second by remember { mutableStateOf(0) }
    LaunchedEffect(key1 = true) {
        while (millisLeft > 0L) {
            delay(1L)
            millisLeft += 1L
            second++;
            if (second > 1000){
                second = 0;
            }
        }
    }
    Row() {
        Column(verticalArrangement = Arrangement.Top) {
            Spacer(
                modifier = Modifier.background(Color.Red).height(second.dp).width(100.dp)
            )
            Surface(onClick = {

            }) {
                Box(modifier = Modifier.background(Color.Cyan))
            }
        }
        Column(verticalArrangement = Arrangement.Top) {
            Spacer(
                modifier = Modifier.background(Color.Yellow).height(second.dp).width(100.dp)
            )
            Surface(onClick = {

            }) {
                Box(modifier = Modifier.background(Color.Cyan))
            }
        }
        Column(verticalArrangement = Arrangement.Top) {
            Spacer(
                modifier = Modifier.background(Color.Green).height(second.dp).width(100.dp)
            )
            Surface(onClick = {

            }) {
                Box(modifier = Modifier.background(Color.Cyan))
            }
        }
        Column(verticalArrangement = Arrangement.Top) {
            Spacer(
                modifier = Modifier.background(Color.Cyan).height(second.dp).width(100.dp)
            )
            Surface(onClick = {
                onPress_algorithm()
            }) {
                Box(modifier = Modifier.background(Color.Black).height(100.dp).width(100.dp))
            }
        }
    }
}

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
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.statusBarsPadding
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.blur
import kotlin.random.Random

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
    val bpm = 138f
    val tileHeightDp = 120f;
    val mPerBeat = 60000f / bpm //minute to millisec
    val tileSpeed = tileHeightDp/mPerBeat

    var score by remember { mutableIntStateOf(0) }
    var topSpacerHeight by remember { mutableFloatStateOf(0f) }

    var millisLeft by remember { mutableLongStateOf(10000L) }
    var second by remember { mutableIntStateOf(0) }

    val activeColumns = remember {
        mutableStateListOf(
            Random.nextInt(4),
            Random.nextInt(4),
            Random.nextInt(4),
            Random.nextInt(4),
            Random.nextInt(4)
        )
    }
    val clickedRows = remember {
        mutableStateListOf(false, false, false, false, false)
    }

    LaunchedEffect(key1 = true) {
        while (true) {
            delay(16L) // ~60fps tick
            topSpacerHeight += tileSpeed * 16f
            if (topSpacerHeight >= tileHeightDp) {
                topSpacerHeight -= tileHeightDp
                for (i in 4 downTo 1) {
                    activeColumns[i] = activeColumns[i - 1]
                    clickedRows[i] = clickedRows[i - 1]
                }
                activeColumns[0] = Random.nextInt(4)
                clickedRows[0] = false
            }
        }
    }
    Box(modifier = Modifier.fillMaxSize()) {
        Row() {
            createColumn(0, topSpacerHeight, tileHeightDp, activeColumns, clickedRows, {score++},  { row ->
                clickedRows[row] = true
            })
            createColumnDivider()
            createColumn(1, topSpacerHeight, tileHeightDp, activeColumns, clickedRows, {score++},  { row ->
                clickedRows[row] = true
            })
            createColumnDivider()
            createColumn(2, topSpacerHeight, tileHeightDp, activeColumns, clickedRows, {score++},  { row ->
                clickedRows[row] = true
            })
            createColumnDivider()
            createColumn(3, topSpacerHeight, tileHeightDp, activeColumns, clickedRows, {score++},  { row ->
                clickedRows[row] = true
            })
        }

    }
}

@Composable
fun createColumn(
    columnIndex: Int,
    topSpacer: Float,
    tileHeightDp: Float,
    activeColumns: List<Int>,
    clickedRows: List<Boolean>,
    updateScore: () -> Unit,
    onTileClick: (Int) -> Unit) {
    Column(verticalArrangement = Arrangement.Top,
        modifier = Modifier.statusBarsPadding()) {
        Box() {
            Column {
                Spacer(modifier = Modifier.height(575.dp))
                Box {
                    Column {
                        Box(
                            modifier = Modifier.height(175.dp).width(100.dp).clickable(onClick = updateScore))
                    }
                    Column {
                        Spacer(modifier = Modifier.height(50.dp))
                        Box(
                            modifier = Modifier.height(150.dp).width(100.dp).clickable(onClick = updateScore))
                    }
                    Column {
                        Spacer(modifier = Modifier.height(75.dp))
                        Box(
                            modifier = Modifier.height(100.dp).width(100.dp).clickable(onClick = updateScore))
                    }
                }
            }
            Column {
                for (row in 0 until 5) {
                    val spacerHeight = if (row == 0) topSpacer else 2f
                    Spacer(
                        modifier = Modifier.height(topSpacer.dp).width(100.dp)
                    )
                    val isClickableTile = (activeColumns[row] == columnIndex) && !clickedRows[row]
                    if (isClickableTile) {
                        Surface(onClick = { row }) {
                            Box(modifier = Modifier.background(Color.Black).height(100.dp).width(100.dp))
                        }
                    } else {
                        val bgColor = if (activeColumns[row] == columnIndex) Color.LightGray else Color.Transparent
                        Box(
                            modifier = Modifier.background(bgColor).height(tileHeightDp.dp).width(100.dp))
                    }
                }
            }
        }
    }
}

@Composable
fun createColumnDivider() {
    Column(modifier = Modifier.statusBarsPadding()) {
        Spacer(
            modifier = Modifier.background(Color.Black).width(4.dp).height(750.dp)
        )
    }
}
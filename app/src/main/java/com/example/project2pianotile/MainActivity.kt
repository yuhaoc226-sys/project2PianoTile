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
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.gestures.snapping.SnapPosition
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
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
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewmodel.compose.viewModel
import java.nio.file.WatchEvent
import kotlin.random.Random
import androidx.compose.foundation.lazy.items


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var selectedSong by rememberSaveable { mutableStateOf<String?>(null) }
            if (selectedSong == null) {
                BeginningPage(
                    onSongClick = { songName ->
                        selectedSong = songName
                    }
                )
            } else {
                rollingScreen()
            }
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
fun BeginningPage(
    songViewModel: SongListViewModel = viewModel(),
    onSongClick: (String) -> Unit
){
    val snackHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    var listStyle by rememberSaveable { mutableStateOf(true) }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(modifier = Modifier.fillMaxWidth()) { }

        Image(
            painter = painterResource(id = R.drawable.disc),
            contentDescription = "Disc image",
            modifier = Modifier.size(150.dp)
        )

        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(all = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            items(songViewModel.getTasks().size) { index ->
                val currentSong = songViewModel.getTasks()[index]
                TaskRow(
                    taskText = currentSong.songName,
                    modify = Modifier
                        .fillMaxWidth()
                        .combinedClickable(
                            onClick = { onSongClick(currentSong.songName) }
                        )
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .background(Color.Cyan)
        ) { }
    }
}

@Composable
fun rollingScreen(){
    val bpm =138f
    val tileHieghtDp = 120f;
    val mPerBeat = 60000f / bpm //minute to millisec
    val tileSpeed =tileHieghtDp/mPerBeat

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
            if (topSpacerHeight >= tileHieghtDp) {
                topSpacerHeight -= tileHieghtDp
                for (i in 4 downTo 1) {
                    activeColumns[i] = activeColumns[i - 1]
                    clickedRows[i] = clickedRows[i - 1]
                }
                activeColumns[0] = Random.nextInt(4)
                clickedRows[0] = false
            }
        }
    }
    Box(modifier = Modifier.fillMaxSize()
        .statusBarsPadding()) {
        Row() {
            createColumn(0, topSpacerHeight, tileHieghtDp, activeColumns, clickedRows, {score++}, { row ->
                clickedRows[row] = true
                score++
            })
            createColumnDivider()
            createColumn(1, topSpacerHeight, tileHieghtDp, activeColumns, clickedRows, {score++}, { row ->
                clickedRows[row] = true
                score++
            })
            createColumnDivider()
            createColumn(2, topSpacerHeight, tileHieghtDp, activeColumns, clickedRows, {score++}, { row ->
                clickedRows[row] = true
                score++
            })
            createColumnDivider()
            createColumn(3, topSpacerHeight, tileHieghtDp, activeColumns, clickedRows, {score++}, { row ->
                clickedRows[row] = true
                score++
            })
        }

    }
}

@Composable
fun createColumn(
    columnIndex: Int,
    topSpacer: Float, tileHieghtDp: Float,
    activeColumns: List<Int>,
    clickedRows: List<Boolean>,
    updateScore: () -> Unit,
    onTileClick: (Int) -> Unit) {
    Box() {
        Column(verticalArrangement = Arrangement.Top) {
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
                }else{
                    val bgColor = if (activeColumns[row] == columnIndex) Color.LightGray else Color.Transparent
                    Box(
                        modifier = Modifier.background(bgColor).height(tileHieghtDp.dp).width(100.dp))
                }
            }
        }
        Column {
            Spacer(modifier = Modifier.height(650.dp))
            Box {
                Column {
                    Box(
                        modifier = Modifier.height(100.dp).width(100.dp).clickable(onClick = updateScore))
                }
            }
        }
    }
}

@Composable
fun createColumnDivider() {
    Column {
        Spacer(
            modifier = Modifier.background(Color.Black).width(4.dp).height(750.dp)
        )
    }
}

@Composable
fun TaskRow(taskText: String, modify : Modifier){
    Card(
        colors = CardDefaults.cardColors(
            contentColor =  Color.White
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        modifier = modify,
    ){
        Text(text = taskText, fontSize = 28.sp, modifier = Modifier.padding(8.dp))
    }
}
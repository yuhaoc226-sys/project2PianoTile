package com.example.project2pianotile


import android.media.MediaPlayer
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.delay
import kotlin.random.Random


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
fun onPress_algorithm() {


}


@Composable
fun rollingScreenHorizontal() {


}


@Composable
fun BeginningPage(
    songViewModel: SongListViewModel = viewModel(),
    onSongClick: (String) -> Unit
) {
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
                        ),
                    score = currentSong.score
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
fun rollingScreen(currentSong: SongInfo) {
    val songInfo = currentSong
    val context = LocalContext.current
    val bpm = 138f
    val tileHieghtDp = 120f
    val mPerBeat = 60000f / bpm // minute to millisec
    val tileSpeed = tileHieghtDp / mPerBeat


    var score by remember { mutableIntStateOf(0) }
    var topSpacerHeight by remember { mutableFloatStateOf(0f) }


    var millisLeft by remember { mutableLongStateOf(10000L) }
    var second by remember { mutableIntStateOf(0) }


    DisposableEffect(Unit) {
        val mediaPlayer = MediaPlayer.create(context, R.raw.rick_roll)
        mediaPlayer?.isLooping = true
        mediaPlayer?.start()


        onDispose {
            if (mediaPlayer?.isPlaying == true) {
                mediaPlayer.stop()
            }
            mediaPlayer?.release()
        }
    }


    val rowCount = 5
    val maxPerRowSpacer = tileHieghtDp / rowCount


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
            topSpacerHeight += (tileSpeed * 16f) / rowCount
            if (topSpacerHeight >= maxPerRowSpacer) {
                topSpacerHeight -= maxPerRowSpacer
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
        Row(modifier = Modifier.offset(y = (-tileHieghtDp).dp)) {
            createColumn(0, topSpacerHeight, tileHieghtDp, activeColumns, clickedRows) { row ->
                clickedRows[row] = true
                score++

            }
            createColumnDivider()
            createColumn(1, topSpacerHeight, tileHieghtDp, activeColumns, clickedRows) { row ->
                clickedRows[row] = true
                score++
            }
            createColumnDivider()
            createColumn(2, topSpacerHeight, tileHieghtDp, activeColumns, clickedRows) { row ->
                clickedRows[row] = true
                score++
            }
            createColumnDivider()
            createColumn(3, topSpacerHeight, tileHieghtDp, activeColumns, clickedRows) { row ->
                clickedRows[row] = true
                songInfo.updateScore
            }
        }
    }
}


@Composable
fun createColumn(
    columnIndex: Int,
    topSpacer: Float, tileHieghtDp: Float,
    activeColumns: List<Int>,
    clickedRows: List<Boolean>,
    onTileClick: (Int) -> Unit) {
    Column(verticalArrangement = Arrangement.Top) {
        val itemHeight = (tileHieghtDp - 2f).dp
        for (row in 0 until 5) {


            val spacerHeight = if (row == 0) topSpacer else 2f
            val isClickableTile = (activeColumns[row] == columnIndex) && !clickedRows[row]
            if (isClickableTile) {
                Surface(
                    onClick = { onTileClick(row) },
                    color = Color.Black,
                    modifier = Modifier
                        .height(itemHeight)
                        .width(100.dp)
                ) {}
            }else{
                val bgColor = if (activeColumns[row] == columnIndex) Color.LightGray else Color.Transparent
                Box(
                    modifier = Modifier.background(bgColor).height(tileHieghtDp.dp).width(100.dp))
            }
        }
    }
}


@Composable
fun createColumnDivider() {
    Column {
        Spacer(
            modifier = Modifier.background(Color.Black).width(4.dp).height(1000.dp)
        )
    }
}


@Composable
fun TaskRow(taskText: String, modify : Modifier, score: Int){
    Card(
        colors = CardDefaults.cardColors(
            contentColor =  Color.White
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        modifier = modify,
    ){
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = taskText, fontSize = 28.sp, modifier = Modifier.padding(8.dp))
            Text(text = "Score: " + score.toString(), fontSize = 28.sp, modifier = Modifier.padding(8.dp))
        }
    }
}

package com.example.project2pianotile

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel

class SongListViewModel : ViewModel() {
    private val _songList = mutableStateListOf(
        SongInfo("badApple", 138f)
    )

    val song: List<SongInfo>
        get() = _songList.toList()

    fun getTasks(): List<SongInfo> = song
}

class SongInfo(
    val songName: String,
    val bpm: Float
)

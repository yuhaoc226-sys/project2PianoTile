package com.example.project2pianotile

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel

class SongListViewModel : ViewModel() {
    private val _songList = mutableStateListOf(
        SongInfo("badApple", 138f)
    )

    fun getTasks(): List<SongInfo> = _songList
}

class SongInfo(
    val songName: String,
    val bpm: Float
)

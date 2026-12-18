package com.example.project2pianotile

import android.content.Context
import androidx.compose.runtime.mutableStateListOf
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.preferencesDataStore
import androidx.lifecycle.ViewModel
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.doublePreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map


val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "game_data")
class SongListViewModel : ViewModel() {
    private val _songList = mutableStateListOf(
        SongInfo("badApple", 138f, 114514)
    )

    val song: List<SongInfo>
        get() = _songList.toList()

    fun getTasks(): List<SongInfo> = song

    fun updateScore(){

    }

}

class SongInfo(
    val songName: String,
    val bpm: Float,
    val score: Int
)

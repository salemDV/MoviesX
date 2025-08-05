package com.example.moviesx

import AppContainer
import DefaultAppContainer
import android.app.Application
import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import com.example.moviesx.data.Favorite_M_T


class MovieApplication : Application() {
    lateinit var container: AppContainer
    lateinit var favorite_M_T: Favorite_M_T
    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer()
        favorite_M_T = Favorite_M_T(applicationContext.dataStore)
    }

}


const val favoriteMT="favorite"
private val Context.dataStore: DataStore<Preferences> by
        preferencesDataStore(
            name = favoriteMT
        )
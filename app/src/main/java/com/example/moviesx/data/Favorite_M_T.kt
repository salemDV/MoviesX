package com.example.moviesx.data

import android.util.Log
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringSetPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import okio.IOException

class Favorite_M_T(private val dataStore: DataStore<Preferences>) {

    val favoriteMoviesSeries:Flow<Set<String>> = dataStore.data
        .catch { exception->

        if (exception is IOException){

            Log.e(TAG,"Error reading",exception)

            emit(emptyPreferences())

        }else{

            throw exception
        }

    }.map{preferences->

        preferences[FAVORITE_MOVIES_SERIES]?: emptySet()

    }



    suspend fun  favorite(moviesSeriesId:String){

        dataStore.edit { preferences ->

            val  currentFavorite = preferences[FAVORITE_MOVIES_SERIES]?: emptySet()

            val newFavorite = if (moviesSeriesId in currentFavorite){

                currentFavorite - moviesSeriesId
            }else{
                currentFavorite + moviesSeriesId
            }
            preferences[FAVORITE_MOVIES_SERIES] = newFavorite
        }

    }


    companion object{
        val FAVORITE_MOVIES_SERIES = stringSetPreferencesKey("favorite_movies_series")
        const val TAG = "Favorite_M_T"

    }

}
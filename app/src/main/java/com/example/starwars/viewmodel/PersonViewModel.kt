package com.example.starwars.viewmodel

import android.util.Log
import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.starwars.model.Person
import com.example.starwars.network.RetrofitInstance
import kotlinx.coroutines.launch

class PersonViewModel : ViewModel() {

    var people by mutableStateOf<List<Person>>(emptyList())
        private set

    var isLoading by mutableStateOf(false)
        private set

    val likedPeople = mutableStateListOf<String>()
    val savedPeople = mutableStateListOf<String>()

    init {
        fetchPeople()
    }

    private fun fetchPeople() {
        viewModelScope.launch {

            isLoading = true

            try {
                val response = RetrofitInstance.api.getPeople()
                people = response

            } catch (e: Exception) {
                Log.e("API_ERROR", "Failed to fetch data", e)
            } finally {
                isLoading = false
            }
        }
    }

    fun toggleLike(name: String) {
        if (likedPeople.contains(name))
            likedPeople.remove(name)
        else
            likedPeople.add(name)
    }

    fun toggleSave(name: String) {
        if (savedPeople.contains(name))
            savedPeople.remove(name)
        else
            savedPeople.add(name)
    }
}
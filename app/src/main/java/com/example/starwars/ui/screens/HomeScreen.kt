package com.example.starwars.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.starwars.model.Person
import com.example.starwars.ui.components.PersonCard
import com.example.starwars.ui.components.ProfileHeader
import com.example.starwars.ui.theme.StarwarsTheme
import com.example.starwars.viewmodel.PersonViewModel
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.ui.Alignment
import android.net.Uri
import androidx.compose.foundation.background
import com.example.starwars.ui.theme.StarWarsDark

@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: PersonViewModel
) {
    if (viewModel.isLoading) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }
        return
    }
    StatelessHomeScreen(
        people = viewModel.people,
        likedPeople = viewModel.likedPeople,
        savedPeople = viewModel.savedPeople,
        onLikeClick = { name -> viewModel.toggleLike(name) },
        onSaveClick = { name -> viewModel.toggleSave(name) },
        onPersonClick = { name ->
            val index = viewModel.people.indexOfFirst { it.name == name }
            navController.navigate("detail/$index")
        }
    )
}

@Composable
fun StatelessHomeScreen(
    people: List<Person>,
    likedPeople: List<String>,
    savedPeople: List<String>,
    onLikeClick: (String) -> Unit,
    onSaveClick: (String) -> Unit,
    onPersonClick: (String) -> Unit
) {
    if (people.isEmpty()) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            androidx.compose.material3.Text("No data available")
        }
        return
    }
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(StarWarsDark),
        contentPadding = PaddingValues(12.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            ProfileHeader(
                likedCount = likedPeople.size,
                savedCount = savedPeople.size
            )
        }

        items(people) { person ->
            PersonCard(
                person = person,
                isLiked = likedPeople.contains(person.name),
                isSaved = savedPeople.contains(person.name),
                onLike = { onLikeClick(person.name) },
                onSave = { onSaveClick(person.name) },
                onClick = { onPersonClick(person.name) }
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun HomeScreenPreview() {
    StarwarsTheme {
        // Mengisi parameter yang sebelumnya hilang agar tidak error
        val dummyData = listOf(
            Person(
                name = "Luke Skywalker",
                gender = "Male",
                birth_year = "19BBY",
                height = "172",
                mass = "77",
                eye_color = "blue",
                hair_color = "blond",
                skin_color = "fair",
                url = "https://swapi.dev/api/people/1/"
            ),
            Person(
                name = "Darth Vader",
                gender = "Male",
                birth_year = "41.9BBY",
                height = "202",
                mass = "136",
                eye_color = "yellow",
                hair_color = "none",
                skin_color = "white",
                url = "https://swapi.dev/api/people/4/"
            ),
            Person(
                name = "Leia Organa",
                gender = "Female",
                birth_year = "19BBY",
                height = "150",
                mass = "49",
                eye_color = "brown",
                hair_color = "brown",
                skin_color = "light",
                url = "https://swapi.dev/api/people/5/"
            )
        )

        StatelessHomeScreen(
            people = dummyData,
            likedPeople = listOf("Luke Skywalker"),
            savedPeople = listOf("Darth Vader"),
            onLikeClick = {},
            onSaveClick = {},
            onPersonClick = {}
        )
    }
}
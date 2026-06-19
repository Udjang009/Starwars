package com.example.starwars.model

data class Person(
    val name: String,
    val gender: String,
    val birth_year: String,
    val height: String,
    val mass: String,
    val eye_color: String,
    val hair_color: String,
    val skin_color: String,
    val url: String
){
    // TAMBAHKAN BLOK INI DI DALAM DATA CLASS
    fun getImageUrl(): String {
        val id = url
            .trimEnd('/')
            .substringAfterLast("/")
            .filter { it.isDigit() }
        return if (id.isNotEmpty()) {
            "https://starwars-visualguide.com/assets/img/characters/$id.jpg"
        }
        else {
            "https://starwars-visualguide.com/assets/img/placeholder.jpg"
        }
    }
}

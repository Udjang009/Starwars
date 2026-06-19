package com.example.starwars.network

import com.example.starwars.model.Person
import retrofit2.http.GET
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory


interface SwapiService {

    @GET("people")
    suspend fun getPeople(): List<Person>
}


object RetrofitInstance {

    val api: SwapiService by lazy {

        Retrofit.Builder()
            .baseUrl("https://swapi.info/api/")
            .addConverterFactory(
                GsonConverterFactory.create()
            )
            .build()
            .create(SwapiService::class.java)

    }

}
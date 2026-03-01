package com.example.rickandmortygame.api

import com.example.rickandmortygame.auth.UserData
import com.example.rickandmortygame.auth.UserDataList
import com.example.rickandmortygame.auth.login.LoginRequest
import com.example.rickandmortygame.auth.registration.RegistrationRequest
import com.example.rickandmortygame.game.CharacterData
import com.example.rickandmortygame.game.AlterUserRequest
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import  retrofit2.http.Query
import retrofit2.http.Path

interface Api {

    @POST("login")
    fun login(@Body request: LoginRequest): Call<UserData>

    @POST("register")
    fun register(@Body request: RegistrationRequest): Call<UserData>

    @POST("alteruser")
    fun alterUser(@Body request: AlterUserRequest): Call<UserData>

    @GET("character")
    fun getCharacters(@Query("page") pageNumber: Int): Call<CharacterData>

    @GET("users")
    fun getUsers(): Call<UserDataList>
}
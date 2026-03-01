package com.example.rickandmortygame.auth

import com.example.rickandmortygame.game.Character

class User (
    val id : Int,
    val name : String,
    val password: String,
    val email : String,
    val score : Int
    )
class UserData (
    val data : User
)
class UserDataList (
    val data : ArrayList<User>
)
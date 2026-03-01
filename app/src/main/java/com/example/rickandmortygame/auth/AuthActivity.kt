package com.example.rickandmortygame.auth

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.rickandmortygame.R
import com.example.rickandmortygame.isUserSaved
import com.example.rickandmortygame.startActivityMain
import com.example.rickandmortygame.auth.login.LoginFragment


class AuthActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_auth)

       /* if(isUserSaved() != -1){
            startActivityMain(isUserSaved())
        }else{*/
            supportFragmentManager
                .beginTransaction()
                .add(R.id.authContainer,LoginFragment())
                .commit()



}
}
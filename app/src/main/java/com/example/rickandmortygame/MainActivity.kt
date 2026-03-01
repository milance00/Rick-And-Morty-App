package com.example.rickandmortygame

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import com.example.rickandmortygame.databinding.ActivityMainBinding
import android.util.Log
import android.view.Menu
import android.view.MenuItem
import com.example.rickandmortygame.auth.User


class MainActivity : AppCompatActivity() {

    lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val user : User = getSavedUser()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbarMain)

        binding.tvUserName.text = user.name
        Log.d("ATVS12345", "SCOREEEEE ${user.score}")
        binding.tvMaxScore.text= user.score.toString()
        binding.apply {
            btnPlay.setOnClickListener {
                startActivityGame()
            }
            btnRankList.setOnClickListener {
                startActivityRankList()

            }
        }

    }
    private fun logout(){
        deleteSharedPreferences("main")
        startActivityAuth()
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.main_menu,menu)
        return super.onCreateOptionsMenu(menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if(item.itemId == R.id.logout)
            logout()
        return super.onOptionsItemSelected(item)
    }

}
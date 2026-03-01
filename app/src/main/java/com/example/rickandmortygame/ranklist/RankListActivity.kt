package com.example.rickandmortygame.ranklist

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.rickandmortygame.R
import com.example.rickandmortygame.api.Api
import com.example.rickandmortygame.api.RetrofitClient
import com.example.rickandmortygame.auth.User
import com.example.rickandmortygame.auth.UserData
import com.example.rickandmortygame.auth.UserDataList
import com.example.rickandmortygame.databinding.ActivityRankListBinding
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class RankListActivity : AppCompatActivity() {
    lateinit var binding : ActivityRankListBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_rank_list)
        binding = ActivityRankListBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbarRankList)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setHomeAsUpIndicator(R.drawable.icon_back)

        val manager = LinearLayoutManager(this, RecyclerView.VERTICAL,false)
        binding.rvUserList.layoutManager = manager


        getUserList();
    }
    private fun getUserList(){
        Log.d("ATVS12345","123   getuserlist")

        RetrofitClient.getClient().create(Api::class.java).getUsers().enqueue(object :
            Callback<UserDataList> {
            override fun onResponse(call: Call<UserDataList>, response: Response<UserDataList>) {
                Log.d("ATVS12345","123   onREsponse")
                if (response.body() == null) {
                    return
                }
                if (!response.isSuccessful) {
                    return
                }

                val userRankList : ArrayList<User> = ArrayList()
                val userData = response.body()!!
                Log.d("ATVS12345","123   ${userData.data[0].name}")

                userRankList.addAll(userData.data)
                setUserRankListAdapter(userRankList)

            }

            override fun onFailure(call: Call<UserDataList>, t: Throwable) {
                Log.d("ATVS12345","123   onFailure")
                Toast.makeText(this@RankListActivity, "${t.localizedMessage}", Toast.LENGTH_SHORT)
                    .show()
            }

        })

    }
    private fun setUserRankListAdapter(userRankList : ArrayList<User>){
        val adapter = RankListAdapter(userRankList)
            binding.rvUserList.adapter = adapter

    }
    override fun onSupportNavigateUp(): Boolean {
        finish()
        return super.onSupportNavigateUp()
    }
}
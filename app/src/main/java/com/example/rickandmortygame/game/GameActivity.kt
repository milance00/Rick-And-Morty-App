package com.example.rickandmortygame.game

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.Editable
import android.widget.Toast
import com.example.rickandmortygame.R
import com.example.rickandmortygame.api.Api
import com.example.rickandmortygame.api.RetrofitClientSecond
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import android.util.Log
import com.example.rickandmortygame.databinding.ActivityGameBinding
import com.bumptech.glide.Glide
import com.example.rickandmortygame.api.RetrofitClient
import com.example.rickandmortygame.auth.User
import com.example.rickandmortygame.auth.UserData
import com.example.rickandmortygame.getSavedUser
import com.example.rickandmortygame.startActivityMain
import com.example.rickandmortygame.updateMaxScore

class GameActivity : AppCompatActivity() {

    lateinit var binding: ActivityGameBinding




    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_game)


        binding = ActivityGameBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.tvScore.text = "Max score ${0}/826"
        getCharacterList(1)
    }

    private fun getCharacterList(pageNumber : Int){
        Log.d("ATVS12345","getCharaterList")
        RetrofitClientSecond.getClient().create(Api::class.java).getCharacters(pageNumber).enqueue(object :
            Callback<CharacterData> {

            override fun onResponse(
                call: Call<CharacterData>,
                response: Response<CharacterData>
            ) {

                val CharacterList : ArrayList<Character> = ArrayList()
                if (response.body() == null) {
                    return
                }
                if (!response.isSuccessful) {
                    return
                }
                val characterData = response.body()!!
                CharacterList.addAll(characterData.results)
                Log.d("ATVS12345","${CharacterList[0].name}")
                setCharacterAdapter(CharacterList,0,pageNumber)
            }

            override fun onFailure(call: Call<CharacterData>, t: Throwable) {
                Log.d("ATVS12345","nope")
                Toast.makeText(this@GameActivity,"${t.localizedMessage}", Toast.LENGTH_SHORT).show()
            }

        })
    }
    private fun setCharacterAdapter(CharacterInfo : ArrayList<Character>, position : Int,pageNumber: Int){

        val textScore = "Max score ${CharacterInfo[position].id-1}/826"
        binding.tvScore.text = textScore
        Glide.with(binding.ivCharacterImg).load(CharacterInfo[position].image).into(binding.ivCharacterImg)
        binding.btnConfirm.setOnClickListener{
        if(checkName(binding.edCharacterName.text,CharacterInfo[position].name)==1) {
            if(CharacterInfo.size > position)
            {
                binding.edCharacterName.clearFocus()
                binding.edCharacterName.text= Editable.Factory.getInstance().newEditable("")
                setCharacterAdapter(CharacterInfo, position + 1,pageNumber)
            }

            else //next page
            {
                binding.edCharacterName.clearFocus()
                binding.edCharacterName.text = Editable.Factory.getInstance().newEditable("")
                getCharacterList(pageNumber + 1)
            }
        }
            else{
                newScore(CharacterInfo[position].id-1)
            binding.edCharacterName.clearFocus()
            binding.edCharacterName.text = Editable.Factory.getInstance().newEditable("")
        }
        }
    }
    private fun checkName(inputCharacterName: Editable?, characterName: String): Int{
        return if(inputCharacterName.toString().uppercase() == characterName.uppercase())
            1;
        else
            0;

    }
    private fun newScore(newScore : Int) {
        val user: User = getSavedUser()
        Log.d("ATVS12345", "newScore")
        if (newScore > user.score) {
            RetrofitClient.getClient().create(Api::class.java)
                .alterUser(AlterUserRequest(user.id, newScore)).enqueue(object :
                Callback<UserData> {
                override fun onResponse(call: Call<UserData>, response: Response<UserData>) {
                    Log.d("ATVS12345", "onResponse newScore")
                    Log.d("ATVS12345", "${user.id}, ${newScore}")
                    if (response.body() == null) {
                        return
                    }
                    if (!response.isSuccessful) {
                        return
                    }
                    Log.d(
                        "ATVS12345",
                        "${response.body()!!}, ${response.body()?.data},${response.body()}"
                    )
                    updateMaxScore(newScore);
                    startActivityMain()

                }

                override fun onFailure(call: Call<UserData>, t: Throwable) {
                    Log.d("ATVS12345", "onFailure newScore")
                    Toast.makeText(this@GameActivity, "${t.localizedMessage}", Toast.LENGTH_SHORT)
                        .show()
                }

            })
        }
        else
            startActivityMain()

    }


}
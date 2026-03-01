package com.example.rickandmortygame.ranklist

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.rickandmortygame.auth.User
import com.example.rickandmortygame.databinding.ItemUserBinding
class RankListAdapter(
    private val userRankList: ArrayList<User>
) : RecyclerView.Adapter<RankListAdapter.RankListViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): RankListViewHolder {

        val binding = ItemUserBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return RankListViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RankListAdapter.RankListViewHolder, position: Int) {
        val user = userRankList[position]
        holder.bind(user,position)
    }

    override fun getItemCount(): Int {
        return userRankList.size
    }
    inner class RankListViewHolder(val binding: ItemUserBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(user: User,position: Int) {

            binding.apply {

                tvRankNumber.text = (position + 1).toString()
                tvUserName.text = user.name
                tvUserScore.text = user.score.toString()

            }
        }
    }
}
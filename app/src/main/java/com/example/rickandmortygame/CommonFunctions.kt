package com.example.rickandmortygame

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import com.example.rickandmortygame.auth.AuthActivity
import com.example.rickandmortygame.auth.User
import com.example.rickandmortygame.game.GameActivity
import com.example.rickandmortygame.ranklist.RankListActivity
import android.util.Log


fun Activity.saveUser(user: User) {
    val sharedPrefs = getSharedPreferences("main", Context.MODE_PRIVATE)
    sharedPrefs.edit()
        .putInt("id", user.id)
        .putString("email", user.email)
        .putString("name",user.name)
        .putInt("score",user.score)
        .putString("password",user.password)
        .apply()
}
fun Activity.updateMaxScore(newScore:Int) {
    val sharedPrefs = getSharedPreferences("main", Context.MODE_PRIVATE)
    sharedPrefs.edit()
        .putInt("score",newScore)
        .apply()
}

fun Activity.isUserSaved(): Int {
    val sharedPrefs = getSharedPreferences("main", Context.MODE_PRIVATE)
    val userId = sharedPrefs.getInt("id", -1)
    return userId
}
fun Activity.getSavedUser(): User {
    val sharedPrefs = getSharedPreferences("main", Context.MODE_PRIVATE)

    val id: Int = sharedPrefs.getInt("id", -1)
    val name: String = sharedPrefs.getString("name", " ")!!
    val email: String = sharedPrefs.getString("email", "")!!
    val score: Int = sharedPrefs.getInt("score", -1)
    val password: String = sharedPrefs.getString("password", "")!!
    return User(id, name, password, email, score)
}

fun Activity.startActivityMain() {
    val intent = Intent(this, MainActivity::class.java)
    startActivity(intent)
    finish()
}
fun Activity.startActivityAuth(){
    val intent = Intent(this,AuthActivity::class.java)
    startActivity(intent)
    finish()
}

fun Activity.internetAvailable() : Boolean {
    val connectivityManager = getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
    val networkCapabilities = connectivityManager.activeNetwork ?: return false
    val activeNetwork = connectivityManager.getNetworkCapabilities(networkCapabilities) ?: return false

    val hasConnection = when {
        activeNetwork.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) -> true
        activeNetwork.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) -> true
        activeNetwork.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET) -> true
        else -> false
    }
//    var hasInternet = false
//    if (hasConnection) {
//        val address = InetAddress.getByName("www.google.com")
//        hasInternet = !address.equals("")
//    }

    return hasConnection
}
fun Activity.startActivityGame(){
    val intent = Intent(this,GameActivity::class.java)
    startActivity(intent)


}
fun Activity.startActivityRankList(){
    val intent = Intent(this,RankListActivity::class.java)
    startActivity(intent)

}
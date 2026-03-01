package com.example.rickandmortygame.auth.login

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import com.example.rickandmortygame.R
import com.example.rickandmortygame.databinding.FragmentLoginBinding
import com.example.rickandmortygame.auth.registration.RegistrationFragment
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import com.example.rickandmortygame.api.RetrofitClient
import com.example.rickandmortygame.auth.UserData
import com.example.rickandmortygame.internetAvailable
import com.example.rickandmortygame.saveUser
import com.example.rickandmortygame.startActivityMain
import com.example.rickandmortygame.api.Api

class LoginFragment : Fragment() {

    private var binding: FragmentLoginBinding? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentLoginBinding.inflate(inflater, container, false)
        return binding!!.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding?.apply {
            btnLogIn.setOnClickListener {
                onLoginClicked()
            }
            btnSignUp.setOnClickListener {
                requireActivity().supportFragmentManager
                    .beginTransaction()
                    .replace(R.id.authContainer, RegistrationFragment())
                    .commit()

            }
        }
    }
    private fun onLoginClicked() {
        binding?.apply {
            val email = edEmail.text.toString()
            val password = edPassword.text.toString()

            val request = LoginRequest(email, password)
            when(request.isValid()) {
                1 -> {
                    showToast("Morate uneti email adresu")
                }
                2 -> {
                    showToast("Morate uneti validnu email adresu")
                }
                3 -> {
                    showToast("Morate uneti lozinku")
                }
                4 -> {
                    showToast("Morate uneti lozinku duzu od 6 karaktera")
                }
                else -> {
                    loginUser(request)
                }
            }
        }
    }
    private fun loginUser(request: LoginRequest) {
        Log.d("ATVSS12354", "login user")
        if (requireActivity().internetAvailable()) {
            Log.d("ATVSS12354", "internet available")
            RetrofitClient.getClient().create(Api::class.java).login(request).enqueue(object:
                Callback<UserData> {
                override fun onResponse(call: Call<UserData>, response: Response<UserData>) {
                    if (response.body() == null) {
                        return
                    }
                    if (!response.isSuccessful) {
                        return
                    }
                    Log.d("ATVSS12354", "good")
                    val rawResponseBody = response.body() ?: "No body content"
                    Log.d("ATVSS12354", "Raw response: $rawResponseBody")
                    val tesbody = response.body()?.data;
                    Log.d("ATVSS12354", "response: ${tesbody?.id}")
                    Log.d("ATVSS12354", "response: ${tesbody?.email}")
                    Log.d("ATVSS12354", "response: ${tesbody?.name}")





                    response.body()?.data?.let { user ->
                        requireActivity().apply {
                            Log.d("ATVSS12354", "very good")
                            Log.d("ATVS12345", "SCORRRRREEEE, ${user.score}")
                            Log.d("ATVSS12354", user.name.toString())
                            Log.d("ATVSS12354", user.email.toString())
                            saveUser(user)
                            Log.d("ATVSS12345", user.id.toString())
                            startActivityMain()
                        }
                    }
                }
                override fun onFailure(call: Call<UserData>, t: Throwable) {
                    showToast("${t.localizedMessage}")
                }
            })
        } else {
            showToast("Proverite svoju internet konekciju")
        }
    }
    fun showToast(message: String) {
        Toast.makeText(requireActivity(), message, Toast.LENGTH_SHORT).show()
    }

}
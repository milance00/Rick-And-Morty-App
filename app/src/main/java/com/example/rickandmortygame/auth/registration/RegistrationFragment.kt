package com.example.rickandmortygame.auth.registration

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.rickandmortygame.R
import com.example.rickandmortygame.auth.login.LoginFragment
import com.example.rickandmortygame.auth.registration.RegistrationRequest
import com.example.rickandmortygame.databinding.FragmentRegistrationBinding
import android.widget.Toast
import com.example.rickandmortygame.api.Api
import com.example.rickandmortygame.api.RetrofitClient
import com.example.rickandmortygame.auth.UserData
import com.example.rickandmortygame.auth.login.LoginRequest
import com.example.rickandmortygame.internetAvailable
import com.example.rickandmortygame.saveUser
import com.example.rickandmortygame.startActivityMain
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response


class RegistrationFragment : Fragment() {

    private var binding: FragmentRegistrationBinding? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentRegistrationBinding.inflate(inflater, container, false)
        return binding!!.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding?.apply {
            btnSignup.setOnClickListener {
                onSignupClicked()
            }
            btnLogin.setOnClickListener {
                requireActivity().supportFragmentManager
                    .beginTransaction()
                    .replace(R.id.authContainer, LoginFragment())
                    .commit()

            }
        }
    }
    private fun onSignupClicked() {
        binding?.apply {
            val name = edFullName.text.toString()
            val email = edEmail.text.toString()
            val password = edPassword.text.toString()

            val request = RegistrationRequest(name, email, password)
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
                5 -> {
                    showToast("Morate uneti ime")
                }
                else -> {
                    registrateUser(request)
                }
            }
        }
    }
    private fun registrateUser(request: RegistrationRequest) {
        Log.d("ATVSS12354", "registrate user")
        if (requireActivity().internetAvailable()) {
            Log.d("ATVSS12354", "internet available")
            RetrofitClient.getClient().create(Api::class.java).register(request).enqueue(object:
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
                            Log.d("ATVSS12354", user.id.toString())
                            Log.d("ATVSS12354", user.name.toString())
                            Log.d("ATVSS12354", user.email.toString())
                            saveUser(user)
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
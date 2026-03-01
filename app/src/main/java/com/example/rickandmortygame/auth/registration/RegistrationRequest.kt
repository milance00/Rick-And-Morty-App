package com.example.rickandmortygame.auth.registration

class RegistrationRequest (val name : String, val email : String, val password : String){
    fun isValid(): Int {
        if(email.isEmpty()) {
            return 1
        }
        if(!email.contains("@")) {
            return 2
        }
        if (password.isEmpty()) {
            return 3
        }
        if (password.length <= 6) {
            return 4
        }
        if (name.isEmpty()) {
            return 5
        }

        return -1
    }
}
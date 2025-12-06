package com.example.auth_final
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory




class CreateUserViewModel : ViewModel() {

    private var api : ApiService
    init {

        val retrofit = Retrofit.Builder()
            .baseUrl("http://ecommerceproject.tryasp.net")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        api = retrofit.create(ApiService::class.java)
    }

    private val _message = MutableStateFlow("")
    val message: StateFlow<String> = _message

    fun createUser(
        userName: String,
        email: String,
        password: String,
        phoneNumber: String
    ) {
        if (userName.isEmpty() || email.isEmpty() || password.isEmpty()  || phoneNumber.isEmpty()) {
            _message.value = "Please fill all fields"
            return
        }

        viewModelScope.launch {
            try {
                val response = api.createUser(
                    CreateUserRequest( email,userName ,phoneNumber, password)
                )
                _message.value = if (response.isSuccessful) {
                    "User created successfully"
                } else {
                    "Error: ${response.code()} - ${response.message()}"
                }
            } catch (e: Exception) {
                _message.value = "Exception: ${e.message}"
            }
        }
    }
}

package com.example.loginmvvm
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
class UserLogInViewModel : ViewModel() {
    private val _state = mutableStateOf(UserLogIn(email = "", password = ""))
    val state: State<UserLogIn> = _state

    private val _message = mutableStateOf("")
    val message: State<String> = _message

    fun onEmailChange(email: String) {
        _state.value = _state.value.copy(email = email)
    }
    fun onPasswordChange(password: String) {
        _state.value = _state.value.copy(password = password)
    }
    private fun isCorrectEmail(email: String): Boolean {
        return android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }
    private fun isCorrectPassword(password: String): Boolean {
        return password.length <= 6
    }

    fun onLogin(): String {
        val email = _state.value.email
        val password = _state.value.password

        return if (isCorrectEmail(email) && isCorrectPassword(password)) {
            _message.value = "LOGIN SUCCESSFUL"
            "LOGIN SUCCESSFUL"
        } else {
            _message.value = "LOGIN FAILED"
            "LOGIN FAILED"
        }
    }
}

package com.example.feriapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.feriapp.model.User
import com.example.feriapp.repository.UserRepository
import com.example.feriapp.utils.Validator

class AutenViewModel : ViewModel() {

    private val userRepository = UserRepository()

    private val _loginState = MutableLiveData<LoginState>()
    val loginState: LiveData<LoginState> = _loginState

    private val _registerState = MutableLiveData<RegisterState>()
    val registerState: LiveData<RegisterState> = _registerState

    fun login(email: String, password: String) {
        when {
            email.isEmpty() -> _loginState.value = LoginState.Error("Ingresa tu correo electrónico")
            password.isEmpty() -> _loginState.value = LoginState.Error("Ingresa tu contraseña")
            !Validator.isValidEmail(email) -> _loginState.value = LoginState.Error("Formato de email inválido")
            !Validator.isValidPassword(password) -> _loginState.value = LoginState.Error("La contraseña debe tener al menos 6 caracteres")
            else -> {
                val isValid = userRepository.validateUser(email, password)
                if (isValid) {
                    _loginState.value = LoginState.Success
                } else {
                    _loginState.value = LoginState.Error("Credenciales incorrectas")
                }
            }
        }
    }

    fun register(
        firstName: String,
        lastName: String,
        email: String,
        password: String,
        birthDate: String,
        gender: String
    ) {
        when {
            !Validator.isValidName(firstName) -> _registerState.value = RegisterState.Error("Ingresa tu nombre")
            !Validator.isValidName(lastName) -> _registerState.value = RegisterState.Error("Ingresa tu apellido")
            email.isEmpty() -> _registerState.value = RegisterState.Error("Ingresa tu correo electrónico")
            password.isEmpty() -> _registerState.value = RegisterState.Error("Crea una contraseña")
            !Validator.isValidEmail(email) -> _registerState.value = RegisterState.Error("Formato de email inválido")
            !Validator.isValidPassword(password) -> _registerState.value = RegisterState.Error("La contraseña debe tener al menos 6 caracteres")
            !Validator.isValidBirthDate(birthDate) -> _registerState.value = RegisterState.Error("Selecciona tu fecha de nacimiento")
            gender.isEmpty() -> _registerState.value = RegisterState.Error("Selecciona tu género")
            userRepository.emailExists(email) -> _registerState.value = RegisterState.Error("Este email ya está registrado")
            else -> {
                val newUser = User(email, password, firstName, lastName, birthDate, gender)
                val success = userRepository.addUser(newUser)
                if (success) {
                    _registerState.value = RegisterState.Success
                } else {
                    _registerState.value = RegisterState.Error("Error al registrar usuario")
                }
            }
        }
    }

    sealed class LoginState {
        object Success : LoginState()
        data class Error(val message: String) : LoginState()
    }

    sealed class RegisterState {
        object Success : RegisterState()
        data class Error(val message: String) : RegisterState()
    }
}
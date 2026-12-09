package com.example.rebuildkz.domain.usecase

import com.example.rebuildkz.domain.model.User
import com.example.rebuildkz.util.Validators

data class AuthValidationResult(
    val isValid: Boolean,
    val errors: List<String>
) {
    val firstError: String? get() = errors.firstOrNull()
}

object AuthRules {
    const val ERR_EMAIL_EMPTY = "Электрондық пошта бос болмауы керек"
    const val ERR_EMAIL_INVALID = "Электрондық пошта дұрыс емес"
    const val ERR_PASSWORD_SHORT = "Құпиясөз кемінде 6 таңба болуы керек"
    const val ERR_NAME_EMPTY = "Аты-жөні бос болмауы керек"
    const val ERR_PHONE_EMPTY = "Телефон бос болмауы керек"
    const val ERR_BLOCKED_POST = "Бұғатталған пайдаланушы хабарлама қоса алмайды"
    const val ERR_BLOCKED_CHAT = "Бұғатталған пайдаланушы чат жаза алмайды"
    const val ERR_NOT_ADMIN = "Әкімші құқығы жоқ"

    fun validateLogin(email: String, password: String): AuthValidationResult {
        val errors = mutableListOf<String>()
        if (Validators.isBlank(email)) errors += ERR_EMAIL_EMPTY
        else if (!Validators.isValidEmail(email)) errors += ERR_EMAIL_INVALID
        if (!Validators.isValidPassword(password)) errors += ERR_PASSWORD_SHORT
        return AuthValidationResult(errors.isEmpty(), errors)
    }

    fun validateRegister(
        name: String,
        email: String,
        password: String,
        phone: String
    ): AuthValidationResult {
        val errors = mutableListOf<String>()
        if (Validators.isBlank(name)) errors += ERR_NAME_EMPTY
        if (Validators.isBlank(email)) errors += ERR_EMAIL_EMPTY
        else if (!Validators.isValidEmail(email)) errors += ERR_EMAIL_INVALID
        if (!Validators.isValidPassword(password)) errors += ERR_PASSWORD_SHORT
        if (Validators.isBlank(phone)) errors += ERR_PHONE_EMPTY
        return AuthValidationResult(errors.isEmpty(), errors)
    }

    fun canPost(user: User?): Boolean = user != null && !user.isBlocked

    fun canChat(user: User?): Boolean = user != null && !user.isBlocked

    fun isAdmin(user: User?): Boolean = user?.role?.name == "ADMIN"
}

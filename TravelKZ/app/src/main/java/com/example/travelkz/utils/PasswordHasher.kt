package com.example.travelkz.utils

import java.security.MessageDigest
import java.security.SecureRandom

object PasswordHasher {
    fun newSalt(): String {
        val bytes = ByteArray(16)
        SecureRandom().nextBytes(bytes)
        return bytes.toHex()
    }

    fun hash(password: String, salt: String): String {
        val digest = MessageDigest.getInstance("SHA-256")
        return digest.digest("$salt:$password".toByteArray(Charsets.UTF_8)).toHex()
    }

    fun verify(password: String, salt: String, expected: String): Boolean {
        return hash(password, salt) == expected
    }

    private fun ByteArray.toHex(): String = joinToString("") { "%02x".format(it) }
}

package com.example.rebuildkz.domain

import com.example.rebuildkz.domain.model.User
import com.example.rebuildkz.domain.model.UserRole
import com.example.rebuildkz.domain.usecase.AuthRules
import com.example.rebuildkz.util.PasswordHasher
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AuthRulesTest {
    @Test
    fun loginRequiresValidEmailAndPassword() {
        assertFalse(AuthRules.validateLogin("", "admin123").isValid)
        assertFalse(AuthRules.validateLogin("bad", "admin123").isValid)
        assertFalse(AuthRules.validateLogin("user@rebuild.kz", "123").isValid)
        assertTrue(AuthRules.validateLogin("user@rebuild.kz", "user123").isValid)
    }

    @Test
    fun registerRejectsEmptyFields() {
        val result = AuthRules.validateRegister("", "a@b.kz", "123456", "")
        assertFalse(result.isValid)
        assertTrue(result.errors.contains(AuthRules.ERR_NAME_EMPTY))
        assertTrue(result.errors.contains(AuthRules.ERR_PHONE_EMPTY))
    }

    @Test
    fun blockedUserCannotPostOrChat() {
        val blocked = User(
            id = 1,
            name = "Bekzat",
            email = "blocked@rebuild.kz",
            passwordHash = PasswordHasher.hash("blocked123"),
            phone = "+7",
            role = UserRole.USER,
            isBlocked = true
        )
        assertFalse(AuthRules.canPost(blocked))
        assertFalse(AuthRules.canChat(blocked))
        assertFalse(AuthRules.isAdmin(blocked))
    }

    @Test
    fun adminRoleDetected() {
        val admin = User(
            id = 2,
            name = "Admin",
            email = "admin@rebuild.kz",
            passwordHash = PasswordHasher.hash("admin123"),
            phone = "+7",
            role = UserRole.ADMIN
        )
        assertTrue(AuthRules.isAdmin(admin))
        assertTrue(AuthRules.canPost(admin))
    }

    @Test
    fun passwordHashIsStable() {
        val hash = PasswordHasher.hash("admin123")
        assertEquals(64, hash.length)
        assertTrue(PasswordHasher.matches("admin123", hash))
        assertFalse(PasswordHasher.matches("wrong", hash))
    }
}

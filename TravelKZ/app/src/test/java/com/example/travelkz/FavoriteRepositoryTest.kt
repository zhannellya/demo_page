package com.example.travelkz

import com.example.travelkz.data.repository.FavoriteRepository
import com.example.travelkz.data.repository.InMemoryFavoriteDataSource
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class FavoriteRepositoryTest {
    private val repository = FavoriteRepository(InMemoryFavoriteDataSource())

    @Test
    fun toggleAddsAndRemovesFavorite() = runTest {
        val userId = "user-1"
        val tourId = "kolsai"
        assertFalse(repository.isFavorite(userId, tourId))
        assertTrue(repository.toggle(userId, tourId))
        assertTrue(repository.isFavorite(userId, tourId))
        assertEquals(1, repository.observe(userId).first().size)
        assertFalse(repository.toggle(userId, tourId))
        assertFalse(repository.isFavorite(userId, tourId))
        assertTrue(repository.observe(userId).first().isEmpty())
    }

    @Test
    fun favoritesArePerUser() = runTest {
        repository.toggle("a", "kolsai")
        repository.toggle("b", "charyn")
        assertTrue(repository.isFavorite("a", "kolsai"))
        assertFalse(repository.isFavorite("a", "charyn"))
        assertTrue(repository.isFavorite("b", "charyn"))
    }
}

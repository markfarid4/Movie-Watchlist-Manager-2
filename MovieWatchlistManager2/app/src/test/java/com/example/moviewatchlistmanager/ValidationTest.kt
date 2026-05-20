package com.example.moviewatchlistmanager

import org.junit.Assert.*
import org.junit.Test

class ValidationTest {

    private fun isValidMovie(title: String, year: Int): Boolean {
        if (title.isBlank()) return false
        if (year < 1900) return false
        if (year > 2100) return false
        return true
    }

    @Test
    fun emptyTitle_isRejected() {
        assertFalse(isValidMovie("", 2010))
    }

    @Test
    fun yearBefore1900_isRejected() {
        assertFalse(isValidMovie("Inception", 1800))
    }

    @Test
    fun yearAfter2100_isRejected() {
        assertFalse(isValidMovie("Inception", 2200))
    }

    @Test
    fun validInput_isAccepted() {
        assertTrue(isValidMovie("Inception", 2010))
    }
}
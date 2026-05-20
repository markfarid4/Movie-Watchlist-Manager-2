package com.example.moviewatchlistmanager

import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.*
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class AddEditMovieFragmentTest {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun userCanEnterMovieDetailsAndSave() {
        onView(withId(R.id.editTextTitle))
            .perform(replaceText("Inception"), closeSoftKeyboard())

        onView(withId(R.id.editTextYear))
            .perform(replaceText("2010"), closeSoftKeyboard())

        onView(withId(R.id.editTextGenre))
            .perform(replaceText("Sci-Fi"), closeSoftKeyboard())

        onView(withId(R.id.saveButton))
            .perform(click())

        onView(withText("Inception (2010) - Sci-Fi"))
            .check(matches(isDisplayed()))
    }

    @Test
    fun emptyTitle_showsValidationError() {
        onView(withId(R.id.saveButton))
            .perform(click())

        onView(withId(R.id.editTextTitle))
            .check(matches(hasErrorText("Title required")))
    }

    @Test
    fun invalidYear_showsValidationError() {
        onView(withId(R.id.editTextTitle))
            .perform(replaceText("Old Movie"), closeSoftKeyboard())

        onView(withId(R.id.editTextYear))
            .perform(replaceText("1800"), closeSoftKeyboard())

        onView(withId(R.id.saveButton))
            .perform(click())

        onView(withId(R.id.editTextYear))
            .check(matches(hasErrorText("Year must be between 1900 and 2100")))
    }

    @Test
    fun deleteButton_removesLastMovie() {
        onView(withId(R.id.editTextTitle))
            .perform(replaceText("Inception"), closeSoftKeyboard())

        onView(withId(R.id.editTextYear))
            .perform(replaceText("2010"), closeSoftKeyboard())

        onView(withId(R.id.editTextGenre))
            .perform(replaceText("Sci-Fi"), closeSoftKeyboard())

        onView(withId(R.id.saveButton))
            .perform(click())

        onView(withId(R.id.deleteButton))
            .perform(click())

        onView(withId(R.id.recyclerViewMovies))
            .check(matches(isDisplayed()))
    }
}
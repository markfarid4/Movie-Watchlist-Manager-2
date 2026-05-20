package com.example.moviewatchlistmanager

import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MovieListFragmentTest {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun recyclerView_isVisibleOnLaunch() {
        onView(withId(R.id.recyclerViewMovies))
            .check(matches(isDisplayed()))
    }

    @Test
    fun addButton_focusesTitleInput() {
        onView(withId(R.id.addButton))
            .perform(click())

        onView(withId(R.id.editTextTitle))
            .check(matches(isDisplayed()))
    }
}
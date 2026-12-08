package com.petvision.app.util

import android.content.Context
import androidx.core.content.edit

object AppPreferences {

    private const val PREFS_NAME =
        "pet_vision_preferences"

    private const val KEY_LARGE_TEXT =
        "large_text"

    private const val KEY_ONBOARDING_COMPLETED =
        "onboarding_completed"

    private const val KEY_DARK_MODE =
        "dark_mode"

    fun isLargeTextEnabled(
        context: Context
    ): Boolean {

        return preferences(context)
            .getBoolean(
                KEY_LARGE_TEXT,
                false
            )
    }

    fun setLargeTextEnabled(
        context: Context,
        enabled: Boolean
    ) {

        preferences(context)
            .edit {
                putBoolean(
                    KEY_LARGE_TEXT,
                    enabled
                )
            }
    }

    fun isDarkModeEnabled(
        context: Context,
        defaultValue: Boolean
    ): Boolean {

        return preferences(context)
            .getBoolean(
                KEY_DARK_MODE,
                defaultValue
            )
    }

    fun setDarkModeEnabled(
        context: Context,
        enabled: Boolean
    ) {

        preferences(context)
            .edit {
                putBoolean(
                    KEY_DARK_MODE,
                    enabled
                )
            }
    }

    fun hasCompletedOnboarding(
        context: Context
    ): Boolean {

        return preferences(context)
            .getBoolean(
                KEY_ONBOARDING_COMPLETED,
                false
            )
    }

    fun setOnboardingCompleted(
        context: Context
    ) {

        preferences(context)
            .edit {
                putBoolean(
                    KEY_ONBOARDING_COMPLETED,
                    true
                )
            }
    }

    private fun preferences(
        context: Context
    ) =
        context.getSharedPreferences(
            PREFS_NAME,
            Context.MODE_PRIVATE
        )
}
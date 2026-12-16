package com.gramsetu.app

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class AuthNavigationTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun `auth session change keeps graph stable and success navigates to home`() {
        composeRule.setContent {
            val navController = rememberNavController()
            var hasActiveSession by remember { mutableStateOf(false) }
            val startDestination =
                rememberAppStartDestination(
                    hasSelectedLanguage = true,
                    hasActiveSession = hasActiveSession,
                )

            Column {
                Text(text = startDestination, modifier = Modifier.testTag("start_destination"))
                Button(onClick = { hasActiveSession = true }) {
                    Text("Activate session")
                }
                NavHost(navController = navController, startDestination = startDestination) {
                    composable("profile_switcher") {
                        Button(onClick = navController::navigateHomeFromProfileSwitcher) {
                            Text("Complete sign in")
                        }
                    }
                    composable("welcome") {
                        Text(text = "Home", modifier = Modifier.testTag("home_destination"))
                    }
                    composable("language_onboarding") {
                        Text("Language")
                    }
                }
            }
        }

        composeRule.onNodeWithTag("start_destination").assertTextEquals("profile_switcher")
        composeRule.onNodeWithText("Activate session").performClick()
        composeRule.onNodeWithTag("start_destination").assertTextEquals("profile_switcher")
        composeRule.onNodeWithText("Complete sign in").performClick()
        composeRule.onNodeWithTag("home_destination").assertIsDisplayed()
    }
}

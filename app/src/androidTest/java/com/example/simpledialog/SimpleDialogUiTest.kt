package com.example.simpledialog

import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import org.junit.Rule
import org.junit.Test

class SimpleDialogUiTest {
    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun dialogOpensAndCloses() {
        composeRule.onNodeWithText("Open Basic Dialog").assertIsDisplayed()
        composeRule.onAllNodesWithText("Simple Dialog").assertCountEquals(0)

        composeRule.onNodeWithText("Open Basic Dialog").performClick()
        composeRule.onNodeWithText("Simple Dialog").assertIsDisplayed()
        composeRule.onNodeWithText(
            "This is a basic dialog built with the Jetpack Compose Dialog component."
        ).assertIsDisplayed()
        composeRule.onNodeWithText("Close").assertIsDisplayed()

        composeRule.onNodeWithText("Close").performClick()
        composeRule.onAllNodesWithText("Simple Dialog").assertCountEquals(0)
    }
}

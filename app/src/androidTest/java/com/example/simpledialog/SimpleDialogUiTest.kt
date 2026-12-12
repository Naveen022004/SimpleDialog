package com.example.simpledialog

import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.example.simpledialog.ui.theme.SimpleDialogTheme
import org.junit.Rule
import org.junit.Test

class SimpleDialogUiTest {
    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun dialogOpensAndCloses() {
        composeRule.onNodeWithText("Open Basic Dialog").assertIsDisplayed()
        composeRule.onNodeWithText("Simple Dialog").assertCountEquals(0)

        composeRule.onNodeWithText("Open Basic Dialog").performClick()
        composeRule.onNodeWithText("Simple Dialog").assertIsDisplayed()

        composeRule.onNodeWithText("Close").performClick()
        composeRule.onNodeWithText("Simple Dialog").assertCountEquals(0)
    }
}

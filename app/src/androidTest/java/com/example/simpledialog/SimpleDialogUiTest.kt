package com.example.simpledialog

import androidx.compose.ui.test.assertDoesNotExist
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import org.junit.Rule
import org.junit.Test

class SimpleDialogUiTest {
    @get:Rule
    val composeRule = createAndroidComposeRule<SimpleDialog>()

    @Test
    fun dialogOpensAndCloseButtonDismissesIt() {
        composeRule.onNodeWithText("Open Basic Dialog").performClick()
        composeRule.onNodeWithText("Simple Dialog").assertIsDisplayed()

        composeRule.onNodeWithText("Close").performClick()
        composeRule.onNodeWithText("Simple Dialog").assertDoesNotExist()
    }
}

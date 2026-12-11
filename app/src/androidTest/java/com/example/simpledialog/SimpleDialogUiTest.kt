package com.example.simpledialog

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.fetchSemanticsNodes
import org.junit.Assert.assertTrue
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
        composeRule.waitForIdle()
        assertTrue(
            "Dialog should be dismissed after tapping Close",
            composeRule.onAllNodesWithText("Simple Dialog").fetchSemanticsNodes().isEmpty()
        )
    }
}

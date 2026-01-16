package com.mycompany.challenge.challengeweatherapp.presentation.screen.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag

private const val ERROR_MESSAGE = "errorMessage"

@Composable
fun ErrorMessage(message: String) {
    Text(
        modifier = Modifier.testTag(ERROR_MESSAGE),
        text = message, color = MaterialTheme.colorScheme.error
    )
}

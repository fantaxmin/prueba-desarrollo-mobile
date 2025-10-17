package com.fantaxmin.mylittleapp.ui.components

import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Email
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.material3.Icon
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview


@Composable
fun EmailTextField(
    modifier: Modifier = Modifier,
) {
    var textState by remember { mutableStateOf("") }
    TextField(
        value = textState,
        onValueChange = { newText -> textState = newText },
        leadingIcon = { Icon(Icons.Outlined.Email ,contentDescription = "Email") },
        modifier = modifier,
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
    )
}

@Preview
@Composable
fun EmailTextFieldPreview() {
    EmailTextField()
}

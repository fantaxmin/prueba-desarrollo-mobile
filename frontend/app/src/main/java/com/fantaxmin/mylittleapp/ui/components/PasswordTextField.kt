package com.fantaxmin.mylittleapp.ui.components

import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun PasswordTextField( modifier: Modifier  ) {
    var textState by remember { mutableStateOf("") };
    var passwordVisible by remember { mutableStateOf(false) };

    TextField(
        value = textState,
        onValueChange = { newText -> textState = newText },
        modifier = modifier,
        singleLine = true,
        visualTransformation = validateHiddenText(passwordVisible),
        keyboardOptions = KeyboardOptions( keyboardType = KeyboardType.Password ),
        trailingIcon = {
            IconButton(onClick = { passwordVisible = !passwordVisible }) {
                Icon( imageVector = validateHiddenIcon( passwordVisible ), contentDescription = descriptionIcon(passwordVisible) )
            }
        }

    )
}
fun validateHiddenText( passwordVisible: Boolean ): VisualTransformation {
    if( passwordVisible ){
        return VisualTransformation.None;
    }else{
        return PasswordVisualTransformation();
    }
}

fun validateHiddenIcon( passwordVisible: Boolean ) : ImageVector {
    if( passwordVisible ){
        return Icons.Outlined.VisibilityOff;
    }else {
        return Icons.Outlined.Visibility;
    }
}

fun descriptionIcon( passwordVisible: Boolean ) : String {
    if( passwordVisible ){
        return "Contraseña visible";
    }else{
        return "Contraseña oculta";
    }
}

@Preview
@Composable
fun PasswordTextFieldPreview() {
    PasswordTextField( modifier = Modifier )
}
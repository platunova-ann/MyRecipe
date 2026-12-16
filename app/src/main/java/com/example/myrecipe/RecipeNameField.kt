package com.example.myrecipe

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun RecipeNameField(
    name: String,
    onNameChange: (String) -> Unit
) {
    OutlinedTextField(
        value = name,
        onValueChange = onNameChange,
        label = { Text("Название рецепта",fontSize = 13.sp) },
        modifier = Modifier.fillMaxWidth()
            .padding(bottom = 16.dp)
//            .background(color = Color(0xFFF5EFC6))



    )

}

@Preview(showBackground = true)
@Composable
fun RecipeNameFieldPreview(
) {
    RecipeNameField(
        name = "суп",
        onNameChange = {}
    )
}

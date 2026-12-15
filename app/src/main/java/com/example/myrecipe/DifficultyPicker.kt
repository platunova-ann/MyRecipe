package com.example.myrecipe

import android.R
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.example.myrecipe.model.Difficulty

@Composable
fun DifficultyPicker(
    selected: Difficulty,
    onSelect: (Difficulty) -> Unit
) {
    Row {
        Difficulty.values().forEach { option ->

            FilterChip(
                selected = option == selected,
                onClick = { onSelect(option) },
                label = { Text(option.name, color = Color(0xFF231815)) }

//                modifier = Modifier
//                    .background(color = Color(0xFFF5EFC6))

            )

        }
    }
}

@Preview(showBackground = true)
@Composable
fun DifficultyPickerPreview() {
    DifficultyPicker(

        selected = Difficulty.EASY,
        onSelect = { }
    )

}

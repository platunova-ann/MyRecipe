package com.example.myrecipe

import android.graphics.Color
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Create
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color as ComposeColor
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

internal val recipeColorPresets = listOf(Color.WHITE, Color.RED, Color.GREEN, Color.YELLOW)

private val rainbow = Brush.linearGradient(
    listOf(
        ComposeColor.Red, ComposeColor.Yellow, ComposeColor.Green,
        ComposeColor.Cyan, ComposeColor.Blue, ComposeColor.Magenta
    )
)

@Composable
fun ColorPickerRow(
    selectedPreset: Int?,
    lastCustomColor: Int?,
    onPresetSelect: (Int) -> Unit,
    onCustomSelect: () -> Unit,
    onOpenColorPicker: () -> Unit
) {
    val square = Modifier.size(48.dp).border(2.dp, ComposeColor.Black)
    Row {
        recipeColorPresets.forEach { color ->
            Box(
                modifier = square.background(ComposeColor(color)).clickable { onPresetSelect(color) },
                contentAlignment = Alignment.Center
            ) {
                if (color == selectedPreset) {
                    Icon(Icons.Default.Check, contentDescription = "Выбранный цвет", tint = ComposeColor.Black)
                }
            }
        }

        val custom = lastCustomColor?.let { ComposeColor(it) }
        val swatch = if (custom == null) square.background(rainbow) else square.background(custom)
        Box(
            modifier = swatch.combinedClickable(
                onClick = if (custom == null) onOpenColorPicker else onCustomSelect,
                onLongClick = onOpenColorPicker,
                onLongClickLabel = "Открыть палитру"
            ),
            contentAlignment = Alignment.Center
        ) {
            if (custom != null) {
                val selected = selectedPreset == null
                Icon(
                    imageVector = if (selected) Icons.Default.Check else Icons.Default.Create,
                    contentDescription = if (selected) "Выбранный цвет" else "Свой цвет",
                    tint = if (custom.luminance() > 0.18f) ComposeColor.Black else ComposeColor.White
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ColorPickerRowPreview() {
    ColorPickerRow(Color.RED, null, {}, {}, {})
}

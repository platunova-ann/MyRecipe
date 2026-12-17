package com.example.myrecipe

import android.graphics.Color
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myrecipe.model.Difficulty
import com.example.myrecipe.model.Recipe
import java.time.LocalDateTime
import androidx.compose.ui.graphics.Color as ComposeColor


@Composable
fun RecipeEditScreen(
    initialRecipe: Recipe? = null,
    onSave: (Recipe) -> Unit = {},
    onOpenColorPicker: (Int) -> Unit = {},
    pickedColor: Int? = null,
    onPickedColorConsumed: () -> Unit = {},

    ) {
    var name by rememberSaveable { mutableStateOf(initialRecipe?.name ?: "") }
    var cookingTimeText by rememberSaveable {
        mutableStateOf(
            initialRecipe?.cookingTimeMin?.toString() ?: ""
        )
    }
    var date by rememberSaveable { mutableStateOf<LocalDateTime?>(initialRecipe?.lastCookedAt) }
    var isTried by rememberSaveable { mutableStateOf(initialRecipe?.isTried ?: false) }
    val initialColor = initialRecipe?.color ?: Color.WHITE
    var selectedPreset by rememberSaveable {
        mutableStateOf(initialColor.takeIf { it in recipeColorPresets })
    }
    var lastCustomColor by rememberSaveable {
        mutableStateOf(initialColor.takeUnless { it in recipeColorPresets })
    }
    val color = selectedPreset ?: lastCustomColor ?: Color.WHITE
    LaunchedEffect(pickedColor) {
        if (pickedColor != null) {
            lastCustomColor = pickedColor
            selectedPreset = null
            onPickedColorConsumed()

        }
    }
    var difficulty by rememberSaveable {
        mutableStateOf(
            initialRecipe?.difficulty ?: Difficulty.EASY
        )
    }
    val cookingTimeMin = cookingTimeText.toIntOrNull()
    val canSave = name.isNotBlank() &&
            cookingTimeMin != null &&
            cookingTimeMin > 0
    Box(
        modifier = Modifier.background(color = ComposeColor(0xFFF5EFC6))
    ) {
        BoxWithConstraints(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.TopCenter
        ) {
            val horizontalPadding = when {
                maxWidth < 360.dp -> 16.dp
                maxWidth < 600.dp -> 32.dp
                else -> 56.dp
            }


            Column(
                modifier = Modifier
                    .widthIn(max = 600.dp)
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .imePadding()
                    .padding(top = 57.dp)
                    .padding(horizontal = horizontalPadding)
                    .alpha(if (isTried) 0.5f else 1f)


            ) {
                RecipeNameField(
                    name = name,
                    onNameChange = { name = it }

                )
                OutlinedTextField(
                    value = cookingTimeText,
                    onValueChange = { cookingTimeText = it },
                    label = { Text("Время приготовления, мин") },
                    modifier = Modifier.fillMaxWidth()

                )
                DatePickerField(date = date, onDateChange = { date = it })
                IsTriedCheckbox(isTried = isTried, onIsTriedChange = { isTried = it })
                ColorPickerRow(
                    lastCustomColor = lastCustomColor,
                    selectedPreset = selectedPreset,
                    onPresetSelect = { selectedPreset = it },
                    onCustomSelect = { selectedPreset = null },
                    onOpenColorPicker = { onOpenColorPicker(color) }
                )
                DifficultyPicker(selected = difficulty, onSelect = { difficulty = it })
                Button(
                    onClick = {
                        val validTime = cookingTimeMin
                        if (validTime != null && validTime > 0) {
                            val recipe = if (initialRecipe != null) {
                                initialRecipe.copy(
                                    name = name,
                                    cookingTimeMin = validTime,
                                    lastCookedAt = date,
                                    isTried = isTried,
                                    color = color,
                                    difficulty = difficulty
                                )
                            } else {
                                Recipe(
                                    name = name,
                                    cookingTimeMin = validTime,
                                    lastCookedAt = date,
                                    isTried = isTried,
                                    color = color,
                                    difficulty = difficulty
                                )
                            }
                            onSave(recipe)
                        }

                    },
                    enabled = canSave
                ) { Text("Сохранить") }

            }
        }
    }

}

@Preview(showBackground = true, name = "Готовый рецепт")
@Composable
fun RecipeEditScreenPreview() {
    RecipeEditScreen()
}



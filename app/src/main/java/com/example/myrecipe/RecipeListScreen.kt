package com.example.myrecipe

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import com.example.myrecipe.model.Recipe
import androidx.compose.material3.Text
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.draw.alpha
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.foundation.layout.Box
import androidx.compose.ui.Alignment
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.TextButton
import androidx.compose.ui.graphics.Color
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.ui.graphics.compositeOver


//0xFF

//RecipeListScreen
//вход: recipes: List<Recipe> и initialSwipeValue, который задаёт начальное положение свайпа
//выход: onAddClick(), onRecipeClick(uid), onDeleteClick(uid)
//Compose Material 3, модель Recipe. Внутри экрана хранится pendingDeleteId

//Кнопка +
//вход Обработчик onAddClick
//выход
//

//Список
//вход Коллекция recipes
//выход События отдельных строк передаются через их обработчики
//через их обработчики	LazyColumn, Recipe.uid как ключ строки

// Строка рецепта
//вход 	Один Recipe. Для отображения используются name и isTried
//выход onRecipeClick(recipe.uid) при нажатии на строку
//Модель Recipe, Compose

//	Диалог подтверждения
//вход pendingDeleteId. При null диалог скрыт, при наличии ID — открыт
//выход Подтверждение вызывает onDeleteClick(uid) и очищает pendingDeleteId. Отмена и закрытие очищают pendingDeleteId
// AlertDialog из Material 3 и доступ к pendingDeleteId

//Область свайпа с кнопкой «Удалить»
//вход uid рецепта и положение свайпа
//выход Нажатие «Удалить» внутри экрана выбирает рецепт для подтверждения. Сейчас это записывается напрямую в pendingDeleteId
//SwipeToDismissBox, состояние свайпа и доступ к pendingDeleteId


//
//вход
//выход
//

@Composable
fun RecipeListScreen(
    recipes: List<Recipe>,
    onRecipeClick: (String) -> Unit,
    onAddClick: () -> Unit,
    onDeleteClick: (String) -> Unit,
    initialSwipeValue: SwipeToDismissBoxValue = SwipeToDismissBoxValue.Settled
) {
    var pendingDeleteId by rememberSaveable { mutableStateOf<String?>(null) }
    val blue = Color(0xFFA5BCD6)
    val beige = Color(0xFFF5EFC6)
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color(0xFFF5EFC6))
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(21.dp)) {

            Button(
                onClick = onAddClick,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF4D0E12),
                    contentColor = Color(0xFFF5EFC6)
                ),
                modifier = Modifier
                    .padding(top = 54.dp, start = 24.dp, end = 24.dp)
                    .size(width = 52.dp, height = 44.dp)
            ) {
                Text("+")
            }

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                items(
                    items = recipes,
                    key = { recipe -> recipe.uid }
                ) { recipe ->
                    val swipeState =
                        rememberSwipeToDismissBoxState(initialValue = initialSwipeValue)

                    SwipeToDismissBox(
                        modifier = Modifier
                            .padding(start = 24.dp, end = 24.dp)
                            .background(
                                color = Color(0xFFA5BCD6),
                                shape = RoundedCornerShape(15.dp)
                            ),
                        state = swipeState,
                        enableDismissFromStartToEnd = false,
                        backgroundContent = {
                            Box(
                                contentAlignment = Alignment.CenterEnd,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(
                                        color = Color(0xFFA5BCD6),
                                        shape = RoundedCornerShape(15.dp)
                                    )
                            ) {
                                Button(
                                    onClick = { pendingDeleteId = recipe.uid },
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = Color(0xFF4D0E12),
                                        contentColor = Color(0xFFF5EFC6),


                                        ), modifier = Modifier
//                                        .size(width = 98.dp, height = 38.dp)
                                        .padding(top = 10.dp, bottom = 10.dp, end = 10.dp)

                                ) {
                                    Text("Удалить")
                                }

                            }

                        }
                    ) {
                        Box(
                            modifier = Modifier
                                .size(342.dp, 58.dp)
                                .fillMaxWidth()
                                .background(
                                    color = blue.copy(alpha = 0.34f).compositeOver(beige),
                                    shape = RoundedCornerShape(15.dp)
                                )
//                                .border(
//                                    width = 1.dp,
//                                    color = Color(0xFF4A2E27),
//                                    shape = RoundedCornerShape(15.dp)
//                                )
                                .clickable { onRecipeClick(recipe.uid) }
                                .padding(16.dp)

                        ) {
                            Text(
                                text = recipe.name,
                                modifier = Modifier.alpha(if (recipe.isTried) 0.5f else 1f)
                            )
                        }


                    }


                }

            }
        }
    }
    pendingDeleteId?.let { recipeId ->
        AlertDialog(
            onDismissRequest = {
                pendingDeleteId = null
            },
            title = { Text("удалить рецепт?") },
            confirmButton = {
                TextButton(onClick = {
                    onDeleteClick(recipeId)
                    pendingDeleteId = null
                })
                {
                    Text("Удалить")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { pendingDeleteId = null },
                    colors = ButtonDefaults.buttonColors(
                        contentColor = Color(0xFF4D0E12)

                    )
                ) {
                    Text("Отмена")
                }

            }
        )
    }


}

@Preview
@Composable
fun RecipeListScreenPreview() {
    RecipeListScreen(
        recipes = listOf(
            Recipe(name = "Борщ", cookingTimeMin = 60),
            Recipe(name = "Щи", cookingTimeMin = 50)
        ),
        onRecipeClick = {},
        onAddClick = {},
        onDeleteClick = {},
    )
}

@Preview
@Preview(name = "Узкий экран", widthDp = 320)
@Composable
fun RecipeListDeletePreview() {
    RecipeListScreen(
        recipes = listOf(
            Recipe(name = "Борщ", cookingTimeMin = 60),
            Recipe(name = "Щи", cookingTimeMin = 50)
        ),
        onRecipeClick = {},
        onAddClick = {},
        onDeleteClick = {},
        initialSwipeValue = SwipeToDismissBoxValue.EndToStart
//        initialSwipeValue: SwipeToDismissBoxValue = SwipeToDismissBoxValue.Settled
    )
}




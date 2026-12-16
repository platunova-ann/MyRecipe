package com.example.myrecipe

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateListOf
import com.example.myrecipe.model.Recipe
import androidx.navigation.NavType
import androidx.navigation.navArgument
import androidx.activity.compose.BackHandler
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.compose.dialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.EnterExitState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.window.DialogProperties
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Alignment
import androidx.compose.ui.input.pointer.pointerInput


@Composable
fun RecipeApp() {
    val navController = rememberNavController()
    val recipes = remember { mutableStateListOf<Recipe>() }
    NavHost(
        navController = navController,
        startDestination = "recipes"
    ) {
        composable("recipes") {

            RecipeListScreen(
                recipes = recipes,
                onRecipeClick = { recipeId ->
                    navController.navigate("recipeEdit?recipeId=$recipeId") {
                        launchSingleTop = true
                    }
                },
                onAddClick = {
                    navController.navigate("recipeEdit") {
                        launchSingleTop = true
                    }
                },
                onDeleteClick = { recipeId ->
                    recipes.removeAll { it.uid == recipeId }
                }

            )
        }
        composable(
            route = "recipeEdit?recipeId={recipeId}",
            arguments = listOf(
                navArgument("recipeId") {
                    type = NavType.StringType
                    nullable = true
                    defaultValue = null
                }
            )
        )
        { backStackEntry ->
            val recipeId = backStackEntry.arguments?.getString("recipeId")
            val initialRecipe = recipes.find { it.uid == recipeId }
            val pickedColor by backStackEntry.savedStateHandle
                .getStateFlow<Int?>("pickedColor", null)
                .collectAsState()
            RecipeEditScreen(

                pickedColor = pickedColor,
                onPickedColorConsumed = {
                    backStackEntry.savedStateHandle.set<Int?>("pickedColor", null)
                },
                initialRecipe = initialRecipe,
                onOpenColorPicker = { color -> navController.navigate("colorPicker/$color") },
                onSave = { recipe ->
                    val index = recipes.indexOfFirst { it.uid == recipe.uid }


                    if (index == -1) {
                        recipes.add(recipe)
                    } else {
                        recipes[index] = recipe
                    }
                    navController.popBackStack()
                }
            )


        }


//MutableTransitionState(false) создаёт состояние перехода.
//        apply { ... } позволяет настроить только что
//        созданный объект и возвращает этот же объект.
//        targetState = true означает «перейти к видимому состоянию».
//        DialogProperties(...) создаёт объект с настройками окна
//        dismissOnBackPress = false отключает стандартное закрытие по «Назад»,
//        чтобы мы могли сначала проиграть уход панели.
//        dismissOnClickOutside = false отключает мгновенное закрытие при тапе снаружи.
//        usePlatformDefaultWidth = false позволяет окну занять всю доступную ширину, чтобы мы могли обработать нажатие в области вокруг палитры

        dialog(
            route = "colorPicker/{color}",
            arguments = listOf(navArgument("color") { type = NavType.IntType }),
            dialogProperties = DialogProperties
                (
                dismissOnBackPress = false,
                dismissOnClickOutside = false,
                usePlatformDefaultWidth = false
            )
        ) { entry ->
            val panelVisuals = remember {
                MutableTransitionState(false).apply {
                    targetState = true
                }
            }
            BackHandler { panelVisuals.targetState = false }
            val isPanelHidden = panelVisuals.isIdle && !panelVisuals.targetState

            LaunchedEffect(isPanelHidden) {
                if (isPanelHidden) {
                    navController.popBackStack()
                }
            }
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .pointerInput(Unit) {
                            detectTapGestures {
                                panelVisuals.targetState = false
                            }
                        }
                )


                val enterDurationMs = 600
                AnimatedVisibility(
                    visibleState = panelVisuals,
                    enter = fadeIn(tween(enterDurationMs)) +
                        scaleIn(tween(enterDurationMs), initialScale = 0.88f),
                    exit = fadeOut(tween(180)) + scaleOut(tween(180), targetScale = 0.88f)
                ) {
                    val dimming by transition.animateFloat(
                        transitionSpec = {
                            tween(if (targetState == EnterExitState.Visible) enterDurationMs else 180)
                        },
                        label = "Palette dimming"
                    ) { state ->
                        if (state == EnterExitState.Visible) 0f else 0.55f
                    }
                    Surface(
                        modifier = Modifier.clip(MaterialTheme.shapes.large).drawWithContent {
                            drawContent()
                            if (dimming > 0f) drawRect(Color.Black, alpha = dimming)
                        }
                    ) {
                        ColorPicker(
                            colorSelected = requireNotNull(entry.arguments).getInt("color"),
                            onColorSelected = { newColor ->
                                navController.previousBackStackEntry
                                    ?.savedStateHandle
                                    ?.set("pickedColor", newColor)
                            },
                            onDismiss = { panelVisuals.targetState = false }
                        )
                    }
                }
            }

        }

    }

}


@Preview
@Composable
fun RecipeAppPreview(
) {
    RecipeApp(


    )


}

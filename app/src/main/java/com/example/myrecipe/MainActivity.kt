package com.example.myrecipe

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.myrecipe.ui.theme.MyRecipeTheme
import androidx.activity.viewModels

class MainActivity : ComponentActivity() {
    private val viewModel by viewModels<RecipeViewModel>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()


        setContent {
            MyRecipeTheme {
                RecipeApp(
                   recipes = viewModel.recipes,
                    onSaveRecipe = viewModel::saveRecipe,
                    onDeleteRecipe = viewModel::deleteRecipe
                )

            }
        }

    }

}


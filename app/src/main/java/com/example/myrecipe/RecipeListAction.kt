package com.example.myrecipe

import android.os.Message
import com.example.myrecipe.model.Recipe

sealed interface RecipeListAction {

    data object AddClicked : RecipeListAction
    data class RecipeClicked(val uid: String) : RecipeListAction

    data class DeleteRequested(val uid: String) : RecipeListAction
    data object DeleteCancelled : RecipeListAction
    data object DeleteConfirmed : RecipeListAction

    data class SaveRequested(val recipe: Recipe) : RecipeListAction

    data object LoadRequested : RecipeListAction
    data class LoadSucceeded(val recipes: List<Recipe>) : RecipeListAction
    data class LoadFailed( val message: String) : RecipeListAction

    data class SaveSucceeded(val recipes: List<Recipe>): RecipeListAction
    data class DeleteSucceeded(val recipes: List<Recipe>): RecipeListAction
    data class WriteFailed(val message: String): RecipeListAction

    data object ErrorDismissed : RecipeListAction

}
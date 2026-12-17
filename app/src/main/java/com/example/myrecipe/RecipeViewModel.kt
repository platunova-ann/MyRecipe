package com.example.myrecipe

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.myrecipe.model.Recipe


class RecipeViewModel : ViewModel() {

    private val _recipes = mutableStateListOf<Recipe>()

    val recipes: List<Recipe>
        get() = _recipes

    fun saveRecipe(recipe: Recipe) {
        val index = _recipes.indexOfFirst { existingRecipe ->
            existingRecipe.uid == recipe.uid
        }
        if (index == -1) {
            _recipes.add(recipe)
        } else {
            _recipes[index] = recipe
        }


    }

    fun deleteRecipe(uid : String){
        val index = _recipes.indexOfFirst { existingUid ->
            existingUid.uid == uid
        }

        if(index > -1){
            _recipes.removeAt(index)
        }

    }

}
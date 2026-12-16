package com.example.myrecipe

import com.example.myrecipe.model.Recipe

data class RecipeListState(
    val recipes: List<Recipe> = emptyList(),
    val pendingDeletedId: String? = null,
    val isLoading: Boolean = false,
    val isSaving: Boolean = false,
    val error: String? = null,
){

}
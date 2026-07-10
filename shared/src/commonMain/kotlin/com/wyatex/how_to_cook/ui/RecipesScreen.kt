package com.wyatex.how_to_cook.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.wyatex.how_to_cook.data.RecipeItem
import com.wyatex.how_to_cook.data.ResourceRepository

@Composable
fun RecipesScreen(onItemClick: (String) -> Unit) {
    var dishes by remember { mutableStateOf<List<RecipeItem>>(emptyList()) }
    
    LaunchedEffect(Unit) {
        dishes = ResourceRepository.getDishes()
    }

    if (dishes.isEmpty()) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center) {
            Text("暂无数据")
        }
    } else {
        RecipeList(items = dishes, onItemClick = onItemClick)
    }
}

package com.wyatex.how_to_cook.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.wyatex.how_to_cook.data.RecipeItem
import com.wyatex.how_to_cook.data.ResourceRepository

@Composable
fun TipsScreen(onItemClick: (String) -> Unit) {
    var tips by remember { mutableStateOf<List<RecipeItem>>(emptyList()) }
    
    LaunchedEffect(Unit) {
        tips = ResourceRepository.getTips()
    }

    if (tips.isEmpty()) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center) {
            Text("暂无数据")
        }
    } else {
        RecipeList(items = tips, onItemClick = onItemClick)
    }
}

package com.wyatex.how_to_cook.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.wyatex.how_to_cook.data.RecipeItem
import com.wyatex.how_to_cook.data.ResourceRepository
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(onItemClick: (String) -> Unit) {
    val coroutineScope = rememberCoroutineScope()
    var recipes by remember { mutableStateOf<List<RecipeItem>>(emptyList()) }
    var searchQuery by remember { mutableStateOf("") }
    
    LaunchedEffect(Unit) {
        recipes = ResourceRepository.loadRecipes()
    }
    
    val filteredRecipes = recipes.filter { 
        it.title.contains(searchQuery, ignoreCase = true) 
    }

    Column(modifier = Modifier.fillMaxSize()) {
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            placeholder = { Text("搜索内容...") },
            singleLine = true
        )
        
        if (filteredRecipes.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center) {
                Text("暂无数据")
            }
        } else {
            RecipeList(items = filteredRecipes, onItemClick = onItemClick)
        }
    }
}

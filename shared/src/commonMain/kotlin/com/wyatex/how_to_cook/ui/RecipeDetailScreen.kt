package com.wyatex.how_to_cook.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mikepenz.markdown.m3.Markdown
import com.wyatex.how_to_cook.data.ResourceRepository

@Composable
fun RecipeDetailScreen(encodedPath: String) {
    val actualPath = encodedPath.replace("___", "/")
    var markdownContent by remember { mutableStateOf<String?>(null) }
    
    LaunchedEffect(actualPath) {
        markdownContent = ResourceRepository.loadMarkdown(actualPath)
    }

    Box(modifier = Modifier.fillMaxSize()) {
        if (markdownContent == null) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
        } else {
            Markdown(
                content = markdownContent!!,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState())
            )
        }
    }
}

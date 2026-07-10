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
import com.mikepenz.markdown.model.ImageData
import com.mikepenz.markdown.model.ImageTransformer
import com.wyatex.how_to_cook.data.ResourceRepository
import org.jetbrains.compose.resources.decodeToImageBitmap
import androidx.compose.ui.graphics.painter.BitmapPainter
import androidx.compose.ui.graphics.ImageBitmap

@Composable
fun RecipeDetailScreen(encodedPath: String) {
    val actualPath = encodedPath.replace("___", "/")
    var markdownContent by remember { mutableStateOf<String?>(null) }
    
    LaunchedEffect(actualPath) {
        markdownContent = ResourceRepository.loadMarkdown(actualPath)
    }

    val imageTransformer = remember(actualPath) {
        object : ImageTransformer {
            @Composable
            override fun transform(link: String): ImageData? {
                val parentDir = actualPath.substringBeforeLast("/")
                var resolvedLink = link
                var currentDir = parentDir
                
                while (resolvedLink.startsWith("../")) {
                    resolvedLink = resolvedLink.removePrefix("../")
                    currentDir = currentDir.substringBeforeLast("/")
                }
                if (resolvedLink.startsWith("./")) {
                    resolvedLink = resolvedLink.removePrefix("./")
                }
                
                val finalPath = "$currentDir/$resolvedLink"
                
                var bitmap by remember(finalPath) { mutableStateOf<ImageBitmap?>(null) }
                
                LaunchedEffect(finalPath) {
                    val bytes = ResourceRepository.loadImageBytes(finalPath)
                    if (bytes != null) {
                        try {
                            bitmap = bytes.decodeToImageBitmap()
                        } catch (e: Exception) {
                            e.printStackTrace()
                        }
                    }
                }
                
                return bitmap?.let {
                    ImageData(painter = BitmapPainter(it))
                }
            }
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        if (markdownContent == null) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
        } else {
            Markdown(
                content = markdownContent!!,
                imageTransformer = imageTransformer,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState())
            )
        }
    }
}

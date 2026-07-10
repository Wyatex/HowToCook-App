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
import androidx.compose.animation.ExperimentalSharedTransitionApi
import com.wyatex.how_to_cook.navigation.LocalAnimatedVisibilityScope
import com.wyatex.how_to_cook.navigation.LocalSharedTransitionScope
import kotlinx.coroutines.delay

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun RecipeDetailScreen(encodedPath: String) {
    val actualPath = encodedPath.replace("___", "/")
    var markdownContent by remember { mutableStateOf<String?>(null) }
    var transitionFinished by remember { mutableStateOf(false) }
    
    LaunchedEffect(Unit) {
        delay(300)
        transitionFinished = true
    }
    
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

    val sharedTransitionScope = LocalSharedTransitionScope.current
    val animatedVisibilityScope = LocalAnimatedVisibilityScope.current

    var boxModifier = Modifier.fillMaxSize()
    if (sharedTransitionScope != null && animatedVisibilityScope != null) {
        with(sharedTransitionScope) {
            boxModifier = Modifier
                .sharedBounds(
                    sharedContentState = rememberSharedContentState(key = "recipe_$encodedPath"),
                    animatedVisibilityScope = animatedVisibilityScope
                )
                .then(boxModifier)
        }
    }

    Box(modifier = boxModifier) {
        if (markdownContent == null || !transitionFinished) {
            // Show nothing or a subtle indicator while transitioning
            // This prevents the heavy Markdown parser from dropping animation frames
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

package com.wyatex.how_to_cook.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.staggeredgrid.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import com.wyatex.how_to_cook.data.RecipeItem
import com.wyatex.how_to_cook.data.ResourceRepository
import com.wyatex.how_to_cook.navigation.LocalAnimatedVisibilityScope
import com.wyatex.how_to_cook.navigation.LocalSharedTransitionScope
import org.jetbrains.compose.resources.decodeToImageBitmap
import androidx.compose.animation.ExperimentalSharedTransitionApi

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun RecipeList(items: List<RecipeItem>, onItemClick: (String) -> Unit) {
    val categoryTranslations = mapOf(
        "aquatic" to "水产",
        "condiment" to "调料",
        "meat_and_poultry" to "肉禽类",
        "meat" to "肉类",
        "meat_dish" to "荤菜",
        "poultry" to "禽类",
        "vegetable" to "蔬菜类",
        "vegetable_dish" to "素菜",
        "egg" to "蛋类",
        "staple" to "主食",
        "dessert" to "甜品",
        "drink" to "饮品",
        "soup" to "汤羹",
        "semi_finished" to "半成品",
        "semi-finished" to "半成品",
        "breakfast" to "早餐",
        "learn" to "学习",
        "advanced" to "进阶技巧",
        "basic" to "基础知识",
        "equipment" to "厨具",
        "vegan" to "素食"
    )

    val groupedItems = items.groupBy { it.subCategory }

    LazyVerticalStaggeredGrid(
        columns = StaggeredGridCells.Adaptive(minSize = 160.dp),
        contentPadding = PaddingValues(16.dp),
        verticalItemSpacing = 16.dp,
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        groupedItems.forEach { (subCategory, subItems) ->
            item(span = StaggeredGridItemSpan.FullLine) {
                val displayName = categoryTranslations[subCategory] ?: subCategory.ifEmpty { "其他" }
                Text(
                    text = displayName,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }
            
            items(subItems) { item ->
                val encodedPath = item.path.replace("/", "___")
                val sharedTransitionScope = LocalSharedTransitionScope.current
                val animatedVisibilityScope = LocalAnimatedVisibilityScope.current

                var cardModifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        onItemClick("RecipeDetail/$encodedPath")
                    }

                if (sharedTransitionScope != null && animatedVisibilityScope != null) {
                    with(sharedTransitionScope) {
                        cardModifier = Modifier
                            .sharedBounds(
                                sharedContentState = rememberSharedContentState(key = "recipe_$encodedPath"),
                                animatedVisibilityScope = animatedVisibilityScope
                            ).then(cardModifier)
                    }
                }

                Card(
                    modifier = cardModifier,
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column {
                        if (item.imagePath != null) {
                            RawImage(
                                path = item.imagePath,
                                modifier = Modifier.fillMaxWidth().height(120.dp)
                            )
                        }
                        Text(
                            text = item.title,
                            modifier = Modifier.padding(12.dp),
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun RawImage(path: String, modifier: Modifier = Modifier, contentDescription: String? = null) {
    var bitmap by remember { mutableStateOf<ImageBitmap?>(null) }
    
    LaunchedEffect(path) {
        val bytes = ResourceRepository.loadImageBytes(path)
        if (bytes != null) {
            try {
                bitmap = bytes.decodeToImageBitmap()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
    
    if (bitmap != null) {
        Image(
            bitmap = bitmap!!,
            contentDescription = contentDescription,
            modifier = modifier,
            contentScale = ContentScale.Crop
        )
    } else {
        Box(modifier = modifier.background(Color.LightGray.copy(alpha = 0.5f)))
    }
}

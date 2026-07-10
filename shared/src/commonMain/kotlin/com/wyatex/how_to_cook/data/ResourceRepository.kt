package com.wyatex.how_to_cook.data

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import org.jetbrains.compose.resources.ExperimentalResourceApi
import howtocook.shared.generated.resources.Res

@Serializable
data class ResourceIndex(
    val resources: List<String>
)

data class RecipeItem(
    val id: String,
    val title: String,
    val path: String,
    val imagePath: String?,
    val category: String, // "tips" or "dishes"
    val subCategory: String // e.g. "aquatic", "condiment"
)

object ResourceRepository {
    private var allRecipes: List<RecipeItem> = emptyList()
    private val json = Json { ignoreUnknownKeys = true }

    @OptIn(ExperimentalResourceApi::class)
    suspend fun loadRecipes(): List<RecipeItem> {
        if (allRecipes.isNotEmpty()) return allRecipes
        try {
            val bytes = Res.readBytes("files/index.json")
            val jsonString = bytes.decodeToString()
            val index = json.decodeFromString<ResourceIndex>(jsonString)
            
            val allFiles = index.resources
            val imageFiles = allFiles.filter { it.endsWith(".jpg", ignoreCase = true) || it.endsWith(".png", ignoreCase = true) || it.endsWith(".webp", ignoreCase = true) }
            
            allRecipes = allFiles.filter { it.endsWith(".md") && (it.contains("/tips/") || it.contains("/dishes/")) }.map { path ->
                val parts = path.split("/")
                val isTips = parts.contains("tips")
                val categoryIndex = parts.indexOf(if (isTips) "tips" else "dishes")
                val category = if (isTips) "tips" else "dishes"
                
                val subCategory = if (parts.size > categoryIndex + 1) parts[categoryIndex + 1] else "其他"
                
                val fileName = parts.last()
                val title = fileName.removeSuffix(".md")
                
                val parentDir = path.substringBeforeLast("/")
                val imagePath = imageFiles.firstOrNull { img ->
                    val imgParentDir = img.substringBeforeLast("/")
                    if (imgParentDir != parentDir) false
                    else {
                        val imgName = img.substringAfterLast("/")
                        imgName.startsWith(title) || imgName.contains("成品") || imgParentDir.substringAfterLast("/") == title
                    }
                } ?: imageFiles.firstOrNull { img ->
                    img.substringBeforeLast("/") == parentDir
                }

                RecipeItem(id = path, title = title, path = path, imagePath = imagePath, category = category, subCategory = subCategory)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return allRecipes
    }

    suspend fun getTips() = loadRecipes().filter { it.category == "tips" }
    suspend fun getDishes() = loadRecipes().filter { it.category == "dishes" }
    
    @OptIn(ExperimentalResourceApi::class)
    suspend fun loadMarkdown(path: String): String {
        return try {
            Res.readBytes("files/$path").decodeToString()
        } catch (e: Exception) {
            "无法加载内容或内容为空: ${e.message}"
        }
    }
    @OptIn(ExperimentalResourceApi::class)
    suspend fun loadImageBytes(path: String): ByteArray? {
        return try {
            Res.readBytes("files/$path")
        } catch (e: Exception) {
            null
        }
    }
}

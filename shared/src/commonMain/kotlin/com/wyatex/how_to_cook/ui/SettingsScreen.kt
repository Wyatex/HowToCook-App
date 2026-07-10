package com.wyatex.how_to_cook.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.wyatex.how_to_cook.theme.*

@Composable
fun SettingsScreen() {
    val currentThemeSettings = LocalThemeSettings.current
    
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("选择主题颜色", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(16.dp))
        
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            val colors = listOf(SakuraPink, SakuraPinkDark, SoftYellow, SoftBlue)
            colors.forEach { color ->
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(color)
                        .clickable {
                            currentThemeSettings.value = currentThemeSettings.value.copy(primaryColor = color)
                        }
                )
            }
        }
        
        Spacer(modifier = Modifier.height(32.dp))
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("深色模式", style = MaterialTheme.typography.titleMedium)
            Switch(
                checked = currentThemeSettings.value.isDarkMode,
                onCheckedChange = { 
                    currentThemeSettings.value = currentThemeSettings.value.copy(isDarkMode = it) 
                }
            )
        }
    }
}

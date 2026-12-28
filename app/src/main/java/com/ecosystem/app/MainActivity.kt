package com.ecosystem.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CollectionsBookmark
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Extension
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val AppBackground = Color(0xFF090A0D)
private val SurfaceColor = Color(0xFF17191F)
private val AccentColor = Color(0xFF8AB4F8)
private val MutedText = Color(0xFF9BA1AE)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                EcosystemApp()
            }
        }
    }
}

@Composable
private fun EcosystemApp() {
    var selectedTab by remember { mutableIntStateOf(0) }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = AppBackground
    ) {
        Scaffold(
            containerColor = AppBackground,
            bottomBar = {
                NavigationBar(
                    containerColor = SurfaceColor,
                    contentColor = Color.White
                ) {
                    NavigationBarItem(
                        selected = selectedTab == 0,
                        onClick = { selectedTab = 0 },
                        icon = { Icon(Icons.Rounded.Explore, contentDescription = "Обзор") },
                        label = { Text("Обзор") }
                    )
                    NavigationBarItem(
                        selected = selectedTab == 1,
                        onClick = { selectedTab = 1 },
                        icon = { Icon(Icons.Rounded.CollectionsBookmark, contentDescription = "Коллекции") },
                        label = { Text("Коллекции") }
                    )
                    NavigationBarItem(
                        selected = selectedTab == 2,
                        onClick = { selectedTab = 2 },
                        icon = { Icon(Icons.Rounded.Extension, contentDescription = "Игры") },
                        label = { Text("Игры") }
                    )
                    NavigationBarItem(
                        selected = selectedTab == 3,
                        onClick = { selectedTab = 3 },
                        icon = { Icon(Icons.Rounded.Person, contentDescription = "Профиль") },
                        label = { Text("Профиль") }
                    )
                }
            }
        ) { innerPadding ->
            when (selectedTab) {
                0 -> OverviewScreen(Modifier.padding(innerPadding))
                1 -> PlaceholderScreen("Коллекции", "Здесь будут твои фильмы, книги, игры и другие находки.", Modifier.padding(innerPadding))
                2 -> PlaceholderScreen("Игры и приложения", "Твои мини-игры и инструменты будут запускаться здесь на весь экран.", Modifier.padding(innerPadding))
                else -> PlaceholderScreen("Профиль", "Твоё личное пространство и настройки.", Modifier.padding(innerPadding))
            }
        }
    }
}

@Composable
private fun OverviewScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 22.dp, vertical = 28.dp),
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = "ECOSYSTEM",
            color = MutedText,
            fontSize = 12.sp,
            letterSpacing = 2.sp,
            fontWeight = FontWeight.SemiBold
        )
        Spacer(Modifier.height(12.dp))
        Text(
            text = "Твоя экосистема.",
            color = Color.White,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = "Всё важное — в одном месте.",
            color = MutedText,
            fontSize = 15.sp
        )
        Spacer(Modifier.height(28.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(containerColor = SurfaceColor)
        ) {
            Column(Modifier.padding(22.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(42.dp)
                            .background(AccentColor.copy(alpha = 0.16f), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Rounded.Explore, contentDescription = null, tint = AccentColor)
                    }
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text("Добро пожаловать", color = Color.White, fontWeight = FontWeight.SemiBold)
                        Text("Начнём наполнять пространство", color = MutedText, fontSize = 12.sp)
                    }
                }
                Spacer(Modifier.height(22.dp))
                Text(
                    "Это пока фундамент приложения. Разделы будем постепенно превращать в полноценные функции.",
                    color = Color(0xFFD5D8E0),
                    fontSize = 14.sp,
                    lineHeight = 21.sp
                )
            }
        }

        Spacer(Modifier.height(18.dp))
        Text("ТВОИ РАЗДЕЛЫ", color = MutedText, fontSize = 11.sp, letterSpacing = 1.5.sp)
        Spacer(Modifier.height(12.dp))
        SectionCard("Коллекции", "Фильмы, сериалы, книги, игры и находки")
        Spacer(Modifier.height(10.dp))
        SectionCard("Игры и приложения", "Мини-игры, инструменты и эксперименты")
        Spacer(Modifier.height(10.dp))
        SectionCard("Профиль", "Твоё пространство и самовыражение")
    }
}

@Composable
private fun SectionCard(title: String, subtitle: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceColor)
    ) {
        Column(Modifier.padding(horizontal = 18.dp, vertical = 16.dp)) {
            Text(title, color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 15.sp)
            Spacer(Modifier.height(4.dp))
            Text(subtitle, color = MutedText, fontSize = 12.sp)
        }
    }
}

@Composable
private fun PlaceholderScreen(title: String, description: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(title, color = Color.White, fontSize = 26.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(10.dp))
        Text(description, color = MutedText, fontSize = 14.sp, lineHeight = 21.sp)
    }
}

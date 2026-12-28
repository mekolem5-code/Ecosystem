package com.ecosystem.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CollectionsBookmark
import androidx.compose.material.icons.rounded.Dashboard
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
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

private val AppBackground = Color(0xFF000000)
private val SurfaceColor = Color(0xFF171717)
private val DockOutline = Color(0xFF1A1A1A)
private val SelectedColor = Color(0xFF383838)
private val AccentColor = Color(0xFF8AB4F8)
private val MutedText = Color(0xFF9B9B9B)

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
                BottomDock(
                    selectedTab = selectedTab,
                    onSelect = { selectedTab = it }
                )
            }
        ) { innerPadding ->
            when (selectedTab) {
                0 -> FeedScreen(Modifier.padding(innerPadding))
                1 -> PlaceholderScreen(
                    "Приложения и игры",
                    "Здесь будут собраны отдельные приложения, мини-игры и инструменты.",
                    Modifier.padding(innerPadding)
                )
                2 -> PlaceholderScreen(
                    "Коллекции",
                    "Здесь будут твои фильмы, сериалы, мультфильмы, книги, музыка и игры.",
                    Modifier.padding(innerPadding)
                )
                else -> PlaceholderScreen(
                    "Профиль",
                    "Твоё личное пространство и настройки.",
                    Modifier.padding(innerPadding)
                )
            }
        }
    }
}

@Composable
private fun BottomDock(
    selectedTab: Int,
    onSelect: (Int) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(AppBackground)
            .navigationBarsPadding()
            .padding(start = 12.dp, end = 12.dp, top = 6.dp, bottom = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Surface(
            modifier = Modifier
                .weight(1f)
                .height(58.dp),
            shape = RoundedCornerShape(50),
            color = AppBackground,
            border = BorderStroke(1.dp, DockOutline)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 5.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                DockItem(
                    selected = selectedTab == 0,
                    onClick = { onSelect(0) },
                    description = "Лента"
                ) {
                    Icon(Icons.Rounded.Home, contentDescription = null, tint = Color.White, modifier = Modifier.size(25.dp))
                }
                DockItem(
                    selected = selectedTab == 1,
                    onClick = { onSelect(1) },
                    description = "Приложения и игры"
                ) {
                    Icon(Icons.Rounded.Dashboard, contentDescription = null, tint = Color.White, modifier = Modifier.size(25.dp))
                }
                DockItem(
                    selected = selectedTab == 2,
                    onClick = { onSelect(2) },
                    description = "Коллекции"
                ) {
                    Icon(Icons.Rounded.CollectionsBookmark, contentDescription = null, tint = Color.White, modifier = Modifier.size(25.dp))
                }
            }
        }

        Surface(
            onClick = { onSelect(3) },
            modifier = Modifier.size(58.dp),
            shape = CircleShape,
            color = if (selectedTab == 3) Color(0xFF484848) else SelectedColor,
            border = BorderStroke(1.dp, DockOutline)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    Icons.Rounded.Person,
                    contentDescription = "Профиль",
                    tint = Color.White,
                    modifier = Modifier.size(26.dp)
                )
            }
        }
    }
}

@Composable
private fun DockItem(
    selected: Boolean,
    onClick: () -> Unit,
    description: String,
    icon: @Composable () -> Unit
) {
    val itemColor by androidx.compose.animation.animateColorAsState(
        targetValue = if (selected) SelectedColor else Color.Transparent,
        animationSpec = androidx.compose.animation.core.tween(durationMillis = 220),
        label = "dockItemColor"
    )

    Surface(
        onClick = onClick,
        modifier = Modifier
            .width(68.dp)
            .height(48.dp),
        shape = RoundedCornerShape(50),
        color = itemColor
    ) {
        Box(contentAlignment = Alignment.Center) {
            icon()
        }
    }
}

@Composable
private fun FeedScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 22.dp, vertical = 28.dp),
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = "ЛЕНТА",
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
                        Icon(Icons.Rounded.Home, contentDescription = null, tint = AccentColor)
                    }
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text("Добро пожаловать", color = Color.White, fontWeight = FontWeight.SemiBold)
                        Text("Твоя личная лента", color = MutedText, fontSize = 12.sp)
                    }
                }
                Spacer(Modifier.height(22.dp))
                Text(
                    "Здесь будут публикации, заметки и обновления твоей экосистемы.",
                    color = Color(0xFFD5D5D5),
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
        SectionCard("Приложения и игры", "Мини-игры, инструменты и эксперименты")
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

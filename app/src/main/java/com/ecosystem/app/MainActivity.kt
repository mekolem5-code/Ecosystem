package com.ecosystem.app

import android.content.Context
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CollectionsBookmark
import androidx.compose.material.icons.rounded.Dashboard
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Menu
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Article
import androidx.compose.material.icons.rounded.GridView
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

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

    Surface(modifier = Modifier.fillMaxSize(), color = AppBackground) {
        Scaffold(
            containerColor = AppBackground,
            bottomBar = {
                BottomDock(selectedTab = selectedTab, onSelect = { selectedTab = it })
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
                else -> ProfileScreen(Modifier.padding(innerPadding))
            }
        }
    }
}

@Composable
private fun BottomDock(selectedTab: Int, onSelect: (Int) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().background(AppBackground).navigationBarsPadding()
            .padding(start = 12.dp, end = 12.dp, top = 6.dp, bottom = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Surface(
            modifier = Modifier.weight(1f).height(58.dp),
            shape = RoundedCornerShape(50),
            color = AppBackground,
            border = BorderStroke(1.dp, DockOutline)
        ) {
            Row(
                modifier = Modifier.fillMaxSize().padding(horizontal = 5.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                DockItem(selectedTab == 0, { onSelect(0) }, "Лента") {
                    Icon(Icons.Rounded.Home, null, tint = Color.White, modifier = Modifier.size(25.dp))
                }
                DockItem(selectedTab == 1, { onSelect(1) }, "Приложения и игры") {
                    Icon(Icons.Rounded.Dashboard, null, tint = Color.White, modifier = Modifier.size(25.dp))
                }
                DockItem(selectedTab == 2, { onSelect(2) }, "Коллекции") {
                    Icon(Icons.Rounded.CollectionsBookmark, null, tint = Color.White, modifier = Modifier.size(25.dp))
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
                Icon(Icons.Rounded.Person, "Профиль", tint = Color.White, modifier = Modifier.size(26.dp))
            }
        }
    }
}

@Composable
private fun DockItem(selected: Boolean, onClick: () -> Unit, description: String, icon: @Composable () -> Unit) {
    val itemColor by animateColorAsState(
        targetValue = if (selected) SelectedColor else Color.Transparent,
        animationSpec = tween(220),
        label = "dockItemColor"
    )
    Surface(
        onClick = onClick,
        modifier = Modifier.width(68.dp).height(48.dp),
        shape = RoundedCornerShape(50),
        color = itemColor
    ) {
        Box(contentAlignment = Alignment.Center) { icon() }
    }
}

@Composable
private fun ProfileScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences("ecosystem_profile", Context.MODE_PRIVATE) }
    var avatarUri by remember { mutableStateOf(prefs.getString("avatar_uri", null)) }
    var description by remember { mutableStateOf(prefs.getString("description", "") ?: "") }
    var status by remember { mutableStateOf(prefs.getString("status", "В сети") ?: "В сети") }
        var showEditEco by remember { mutableStateOf(false) }
    var showSettings by remember { mutableStateOf(false) }
    var selectedProfileSection by remember { mutableIntStateOf(0) }

    val photoPicker = rememberLauncherForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri: Uri? ->
        if (uri != null) {
            try {
                context.contentResolver.takePersistableUriPermission(
                    uri,
                    android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION
                )
            } catch (_: Exception) { }
            avatarUri = uri.toString()
            prefs.edit().putString("avatar_uri", avatarUri).apply()
        }
    }

    Column(
        modifier = modifier.fillMaxSize().background(AppBackground).verticalScroll(rememberScrollState())
            .padding(horizontal = 22.dp)
    ) {
        Spacer(Modifier.height(24.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
            Box(
                modifier = Modifier.size(38.dp).clip(CircleShape).clickable { showSettings = true },
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Rounded.Menu, contentDescription = "Настройки", tint = Color.White, modifier = Modifier.size(23.dp))
            }
        }
        Spacer(Modifier.height(12.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            ProfileAvatar(avatarUri = avatarUri, context = context, onClick = {
                photoPicker.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
            })
            Spacer(Modifier.width(16.dp))
            Column {
                Text("User", color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(5.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("@username", color = Color.White, fontSize = 14.sp)
                    Text("  ·  ", color = Color(0xFF777777), fontSize = 11.sp)
                    Text("prn", color = Color.White, fontSize = 14.sp)
                    Text("  /  ", color = Color(0xFF777777), fontSize = 12.sp)
                    Text("mbti", color = Color.White, fontSize = 14.sp)
                }
            }
        }
        Spacer(Modifier.height(17.dp))
        if (description.isNotBlank()) {
            Text(description, color = Color(0xFFDADADA), fontSize = 14.sp, lineHeight = 20.sp,
                modifier = Modifier.fillMaxWidth())
        }
        Spacer(Modifier.height(18.dp))
        Row(
            modifier = Modifier.clip(RoundedCornerShape(18.dp)).padding(horizontal = 2.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.size(7.dp).shadow(14.dp, CircleShape, ambientColor = Color.White, spotColor = Color.White)
                    .background(Color.White, CircleShape)
            )
            Spacer(Modifier.width(10.dp))
            Text(status, color = Color.White, fontSize = 14.sp)
        }
        Spacer(Modifier.height(20.dp))
        Surface(
            onClick = { showEditEco = true },
            modifier = Modifier.fillMaxWidth().height(44.dp),
            shape = RoundedCornerShape(50),
            color = Color.Transparent,
            border = BorderStroke(1.dp, Color(0xFF777777))
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text("изменить eco", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp)
            }
        }
        Spacer(Modifier.height(24.dp))
        ProfileSectionSwitcher(selectedSection = selectedProfileSection, onSelect = { selectedProfileSection = it })
        Spacer(Modifier.height(18.dp))
        ProfileSectionContent(selectedSection = selectedProfileSection)
        Spacer(Modifier.height(24.dp))
    }

    if (showEditEco) {
        InfoDialog("Изменить Eco", "Редактирование профиля добавим на следующем этапе.") { showEditEco = false }
    }
    if (showSettings) {
        ProfileSettingsDialog(description, status, { newDescription, newStatus ->
            description = newDescription
            status = newStatus.ifBlank { "В сети" }
            prefs.edit().putString("description", description).putString("status", status).apply()
            showSettings = false
        }, { showSettings = false })
    }
}

@Composable
private fun ProfileAvatar(avatarUri: String?, context: Context, onClick: () -> Unit) {
    var bitmap by remember(avatarUri) { mutableStateOf<android.graphics.Bitmap?>(null) }
    LaunchedEffect(avatarUri) {
        bitmap = if (avatarUri == null) null else withContext(Dispatchers.IO) {
            try {
                val uri = Uri.parse(avatarUri)
                LocalBitmapLoader.load(context, uri)
            } catch (_: Exception) { null }
        }
    }
    Box(
        modifier = Modifier.size(78.dp).clip(CircleShape).background(Color(0xFF555555))
            .border(1.dp, Color(0xFF666666), CircleShape).clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        if (bitmap != null) {
            Image(bitmap!!.asImageBitmap(), contentDescription = "Аватарка профиля",
                modifier = Modifier.fillMaxSize().clip(CircleShape), contentScale = ContentScale.Crop)
        } else {
            Box(Modifier.size(58.dp).background(Color(0xFF777777), CircleShape), contentAlignment = Alignment.Center) {
                Icon(Icons.Rounded.Add, contentDescription = "Добавить фото", tint = Color.White, modifier = Modifier.size(30.dp))
            }
        }
    }
}

private object LocalBitmapLoader {
    fun load(context: Context, uri: Uri): android.graphics.Bitmap? {
        return try {
            context.contentResolver.openInputStream(uri)?.use { stream -> BitmapFactory.decodeStream(stream) }
        } catch (_: Exception) { null }
    }
}

@Composable
private fun EditProfileDialog(title: String, initial: String, placeholder: String, onSave: (String) -> Unit, onDismiss: () -> Unit) {
    var value by remember(title) { mutableStateOf(initial) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = {
            OutlinedTextField(value = value, onValueChange = { value = it }, placeholder = { Text(placeholder) },
                modifier = Modifier.fillMaxWidth(), maxLines = 4)
        },
        confirmButton = { TextButton(onClick = { onSave(value.trim()) }) { Text("Сохранить") } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Отмена") } },
        containerColor = Color(0xFF202020),
        titleContentColor = Color.White,
        textContentColor = Color.White
    )
}

@Composable
private fun ProfileSettingsDialog(initialDescription: String, initialStatus: String, onSave: (String, String) -> Unit, onDismiss: () -> Unit) {
    var description by remember { mutableStateOf(initialDescription) }
    var status by remember { mutableStateOf(initialStatus) }
    AlertDialog(onDismissRequest = onDismiss, title = { Text("Настройки профиля") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Описание", color = Color.White, fontSize = 13.sp)
                OutlinedTextField(value = description, onValueChange = { description = it },
                    placeholder = { Text("Расскажи немного о себе") }, modifier = Modifier.fillMaxWidth(), maxLines = 3)
                Text("Статус", color = Color.White, fontSize = 13.sp)
                OutlinedTextField(value = status, onValueChange = { status = it },
                    placeholder = { Text("В сети") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
            }
        },
        confirmButton = { TextButton(onClick = { onSave(description.trim(), status.trim()) }) { Text("Сохранить") } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Отмена") } },
        containerColor = Color(0xFF202020), titleContentColor = Color.White, textContentColor = Color.White)
}

@Composable
private fun InfoDialog(title: String, message: String, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = { Text(message) },
        confirmButton = { TextButton(onClick = onDismiss) { Text("Понятно") } },
        containerColor = Color(0xFF202020),
        titleContentColor = Color.White,
        textContentColor = Color.White
    )
}

@Composable
private fun ProfileSectionSwitcher(selectedSection: Int, onSelect: (Int) -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth().height(44.dp),
        shape = RoundedCornerShape(50),
        color = Color.Transparent,
        border = BorderStroke(1.dp, Color(0xFF777777))
    ) {
        Row(
            modifier = Modifier.fillMaxSize().padding(4.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            ProfileSectionIcon(0, selectedSection == 0, Icons.Rounded.AutoStories, "Полки", onSelect, Modifier.weight(1f))
            ProfileSectionIcon(1, selectedSection == 1, Icons.Rounded.Article, "Посты", onSelect, Modifier.weight(1f))
            ProfileSectionIcon(2, selectedSection == 2, Icons.Rounded.GridView, "Коллекции", onSelect, Modifier.weight(1f))
        }
    }
}

@Composable
private fun ProfileSectionIcon(
    index: Int,
    selected: Boolean,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    description: String,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val background by animateColorAsState(
        targetValue = if (selected) Color(0xFF303030) else Color.Transparent,
        animationSpec = tween(180),
        label = "profileSectionSelection"
    )
    Surface(
        onClick = { onSelect(index) },
        modifier = modifier.fillMaxSize(),
        shape = RoundedCornerShape(50),
        color = background
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(icon, contentDescription = description, tint = Color.White, modifier = Modifier.size(23.dp))
        }
    }
}

@Composable
private fun ProfileSectionContent(selectedSection: Int) {
    when (selectedSection) {
        0 -> Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("ПОЛКИ", color = MutedText, fontSize = 10.sp, letterSpacing = 1.5.sp)
            ProfileEmptyContent("Панорамные баннеры твоих полок будут здесь.")
        }
        1 -> Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("ПОСТЫ", color = MutedText, fontSize = 10.sp, letterSpacing = 1.5.sp)
            ProfileEmptyContent("Твои посты будут отображаться здесь отдельными карточками.")
        }
        else -> Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("КОЛЛЕКЦИИ", color = MutedText, fontSize = 10.sp, letterSpacing = 1.5.sp)
            ProfileEmptyContent("Раздел коллекций пока в разработке.")
        }
    }
}

@Composable
private fun ProfileEmptyContent(message: String) {
    Box(
        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(22.dp))
            .background(Color(0xFF101010))
            .border(1.dp, Color(0xFF292929), RoundedCornerShape(22.dp))
            .padding(horizontal = 18.dp, vertical = 24.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(message, color = Color(0xFF888888), fontSize = 13.sp, lineHeight = 19.sp)
    }
}

@Composable
private fun FeedScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize().padding(horizontal = 22.dp, vertical = 28.dp),
        verticalArrangement = Arrangement.Top
    ) {
        Text("ЛЕНТА", color = MutedText, fontSize = 12.sp, letterSpacing = 2.sp, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(12.dp))
        Text("Твоя экосистема.", color = Color.White, fontSize = 30.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        Text("Всё важное — в одном месте.", color = MutedText, fontSize = 15.sp)
        Spacer(Modifier.height(28.dp))
        Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(containerColor = SurfaceColor)) {
            Column(Modifier.padding(22.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(42.dp).background(AccentColor.copy(alpha = 0.16f), CircleShape), contentAlignment = Alignment.Center) {
                        Icon(Icons.Rounded.Home, null, tint = AccentColor)
                    }
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text("Добро пожаловать", color = Color.White, fontWeight = FontWeight.SemiBold)
                        Text("Твоя личная лента", color = MutedText, fontSize = 12.sp)
                    }
                }
                Spacer(Modifier.height(22.dp))
                Text("Здесь будут публикации, заметки и обновления твоей экосистемы.",
                    color = Color(0xFFD5D5D5), fontSize = 14.sp, lineHeight = 21.sp)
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
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceColor)) {
        Column(Modifier.padding(horizontal = 18.dp, vertical = 16.dp)) {
            Text(title, color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 15.sp)
            Spacer(Modifier.height(4.dp))
            Text(subtitle, color = MutedText, fontSize = 12.sp)
        }
    }
}

@Composable
private fun PlaceholderScreen(title: String, description: String, modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally) {
        Text(title, color = Color.White, fontSize = 26.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(10.dp))
        Text(description, color = MutedText, fontSize = 14.sp, lineHeight = 21.sp)
    }
}

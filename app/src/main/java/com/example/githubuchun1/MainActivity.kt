//package com.example.githubuchun1
//
//import android.os.Bundle
//import androidx.activity.ComponentActivity
//import androidx.activity.compose.setContent
//import androidx.activity.enableEdgeToEdge
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.padding
//import androidx.compose.material3.Scaffold
//import androidx.compose.material3.Text
//import androidx.compose.runtime.Composable
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.tooling.preview.Preview
//import com.example.githubuchun1.ui.theme.GitHubUchun1Theme
//
//class MainActivity : ComponentActivity() {
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
//        setContent {
//            GitHubUchun1Theme {
//                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    Greeting(
//                        name = "Android",
//                        modifier = Modifier.padding(innerPadding)
//                    )
//                }
//            }
//        }
//    }
//}
//
//@Composable
//fun Greeting(name: String, modifier: Modifier = Modifier) {
//    Text(
//        text = "Hello $name!",
//        modifier = modifier
//    )
//}
//
//@Preview(showBackground = true)
//@Composable
//fun GreetingPreview() {
//    GitHubUchun1Theme {
//        Greeting("Android")
//    }
//}

//
//package com.example.simpletodoapp // <-- O'zingizning package nomingizni qoldiring
//
//import android.os.Bundle
//import androidx.activity.ComponentActivity
//import androidx.activity.compose.setContent
//import androidx.compose.foundation.layout.*
//import androidx.compose.foundation.lazy.LazyColumn
//import androidx.compose.foundation.lazy.items
//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.filled.Add
//import androidx.compose.material.icons.filled.Delete
//import androidx.compose.material3.*
//import androidx.compose.runtime.*
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.text.style.TextDecoration
//import androidx.compose.ui.unit.dp
//
//// Vazifa modeli
//data class Task(
//    val id: Int,
//    val title: String,
//    val isDone: Boolean = false
//)
//
//class MainActivity : ComponentActivity() {
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        setContent {
//            MaterialTheme {
//                Surface(
//                    modifier = Modifier.fillMaxSize(),
//                    color = MaterialTheme.colorScheme.background
//                ) {
//                    TodoScreen()
//                }
//            }
//        }
//    }
//}
//
//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun TodoScreen() {
//    var taskText by remember { mutableStateOf("") }
//    var tasks by remember { mutableStateOf(listOf<Task>()) }
//    var nextId by remember { mutableIntStateOf(1) }
//
//    Scaffold(
//        topBar = {
//            TopAppBar(
//                title = { Text("Mening Vazifalarim") },
//                colors = TopAppBarDefaults.topAppBarColors(
//                    containerColor = MaterialTheme.colorScheme.primaryContainer,
//                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
//                )
//            )
//        }
//    ) { paddingValues ->
//        Column(
//            modifier = Modifier
//                .fillMaxSize()
//                .padding(paddingValues)
//                .padding(16.dp)
//        ) {
//            // Yangi vazifa kiritish qismi
//            Row(
//                modifier = Modifier.fillMaxWidth(),
//                verticalAlignment = Alignment.CenterVertically
//            ) {
//                OutlinedTextField(
//                    value = taskText,
//                    onValueChange = { taskText = it },
//                    label = { Text("Yangi vazifa...") },
//                    modifier = Modifier.weight(1f),
//                    singleLine = true
//                )
//                Spacer(modifier = Modifier.width(8.dp))
//                Button(
//                    onClick = {
//                        if (taskText.isNotBlank()) {
//                            tasks = tasks + Task(id = nextId++, title = taskText.trim())
//                            taskText = ""
//                        }
//                    },
//                    modifier = Modifier.height(56.dp)
//                ) {
//                    Icon(Icons.Default.Add, contentDescription = "Qo'shish")
//                }
//            }
//
//            Spacer(modifier = Modifier.height(16.dp))
//
//            // Vazifalar ro'yxati
//            if (tasks.isEmpty()) {
//                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
//                    Text(
//                        text = "Hozircha vazifalar yo'q",
//                        style = MaterialTheme.typography.bodyLarge,
//                        color = MaterialTheme.colorScheme.onSurfaceVariant
//                    )
//                }
//            } else {
//                LazyColumn(
//                    verticalArrangement = Arrangement.spacedBy(8.dp)
//                ) {
//                    items(tasks, key = { it.id }) { task ->
//                        TaskItem(
//                            task = task,
//                            onToggle = {
//                                tasks = tasks.map {
//                                    if (it.id == task.id) it.copy(isDone = !it.isDone) else it
//                                }
//                            },
//                            onDelete = {
//                                tasks = tasks.filter { it.id != task.id }
//                            }
//                        )
//                    }
//                }
//            }
//        }
//    }
//}
//
//@Composable
//fun TaskItem(
//    task: Task,
//    onToggle: () -> Unit,
//    onDelete: () -> Unit
//) {
//    Card(
//        modifier = Modifier.fillMaxWidth(),
//        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
//    ) {
//        Row(
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(horizontal = 12.dp, vertical = 8.dp),
//            verticalAlignment = Alignment.CenterVertically
//        ) {
//            Checkbox(
//                checked = task.isDone,
//                onCheckedChange = { onToggle() }
//            )
//            Text(
//                text = task.title,
//                modifier = Modifier
//                    .weight(1f)
//                    .padding(horizontal = 8.dp),
//                style = MaterialTheme.typography.bodyLarge.copy(
//                    textDecoration = if (task.isDone) TextDecoration.LineThrough else TextDecoration.None
//                )
//            )
//            IconButton(onClick = onDelete) {
//                Icon(
//                    imageVector = Icons.Default.Delete,
//                    contentDescription = "O'chirish",
//                    tint = MaterialTheme.colorScheme.error
//                )
//            }
//        }
//    }
//}




package com.example.meningkutubxonam // <-- O'zingizning package nomingizni yozing

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

// 2-qadam: Ma'lumot modeli
data class Kitob(
    val id: Int,
    val nomi: String,
    val muallif: String,
    val muqovaRangi: Color,
    val isFavorite: Boolean = false,
    val rasmResId: Int? = null // Ixtiyoriy: drawable rasm resursi (masalan, R.drawable.book1)
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MeningKutubxonamEkrani()
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MeningKutubxonamEkrani() {
    // 2-qadam: 5 ta sevimli kitob ro'yxati
    var kitoblar by remember {
        mutableStateOf(
            listOf(
                Kitob(1, "O‘tkan kunlar", "Abdulla Qodiriy", Color(0xFF4E6E58), isFavorite = true),
                Kitob(2, "Kecha va kunduz", "Cho‘lpon", Color(0xFF8C5A3C), isFavorite = false),
                Kitob(3, "Atom odatlar", "James Clear", Color(0xFF3B5998), isFavorite = true),
                Kitob(4, "1984", "George Orwell", Color(0xFF6D4C41), isFavorite = false),
                Kitob(5, "Alkimyogar", "Paulo Coelho", Color(0xFF2E7D6B), isFavorite = false)
            )
        )
    }

    var yangiKitobDialogOchiq by remember { mutableStateOf(false) }
    var yangiNomi by remember { mutableStateOf("") }
    var yangiMuallif by remember { mutableStateOf("") }

    // 1-qadam: Scaffold — TopAppBar va FloatingActionButton (+)
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Mening kutubxonam",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.SemiBold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { yangiKitobDialogOchiq = true },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ) {
                Icon(
                    imageVector = Icons.Filled.Add,
                    contentDescription = "Yangi kitob qo‘shish"
                )
            }
        }
    ) { innerPadding ->
        // 3-qadam: LazyColumn ichida kartochkalar
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(kitoblar, key = { it.id }) { kitob ->
                KitobKartochkasi(
                    kitob = kitob,
                    onFavoriteClick = {
                        kitoblar = kitoblar.map { item ->
                            if (item.id == kitob.id) {
                                item.copy(isFavorite = !item.isFavorite)
                            } else {
                                item
                            }
                        }
                    }
                )
            }
        }
    }

    // (+) tugmasi bosilganda yangi kitob qo'shish oynasi
    if (yangiKitobDialogOchiq) {
        AlertDialog(
            onDismissRequest = { yangiKitobDialogOchiq = false },
            title = { Text("Yangi kitob qo‘shish", style = MaterialTheme.typography.titleMedium) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = yangiNomi,
                        onValueChange = { yangiNomi = it },
                        label = { Text("Kitob nomi") },
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = yangiMuallif,
                        onValueChange = { yangiMuallif = it },
                        label = { Text("Muallif") },
                        singleLine = true
                    )
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        if (yangiNomi.isNotBlank() && yangiMuallif.isNotBlank()) {
                            val keyingiId = (kitoblar.maxOfOrNull { it.id } ?: 0) + 1
                            val ranglar = listOf(
                                Color(0xFF5C6BC0),
                                Color(0xFF00897B),
                                Color(0xFFD84315),
                                Color(0xFF6A1B9A)
                            )
                            kitoblar = kitoblar + Kitob(
                                id = keyingiId,
                                nomi = yangiNomi.trim(),
                                muallif = yangiMuallif.trim(),
                                muqovaRangi = ranglar[keyingiId % ranglar.size]
                            )
                            yangiNomi = ""
                            yangiMuallif = ""
                            yangiKitobDialogOchiq = false
                        }
                    }
                ) {
                    Text("Qo‘shish")
                }
            },
            dismissButton = {
                TextButton(onClick = { yangiKitobDialogOchiq = false }) {
                    Text("Bekor qilish")
                }
            }
        )
    }
}

@Composable
fun KitobKartochkasi(
    kitob: Kitob,
    onFavoriteClick: () -> Unit
) {
    // 3-qadam: ElevatedCard + tungi rejimda mos ranglar
    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
            contentColor = MaterialTheme.colorScheme.onSurface
        ),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 3.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Muqova: ContentScale.Crop va yumaloq burchak
            Box(
                modifier = Modifier
                    .size(width = 68.dp, height = 92.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(kitob.muqovaRangi),
                contentAlignment = Alignment.Center
            ) {
                if (kitob.rasmResId != null) {
                    Image(
                        painter = painterResource(id = kitob.rasmResId),
                        contentDescription = "${kitob.nomi} muqovasi",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    Text(
                        text = kitob.nomi.take(2).uppercase(),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }

            Spacer(modifier = Modifier.width(14.dp))

            // Nom va muallif — Material 3 Typography bilan
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = kitob.nomi,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = kitob.muallif,
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Bonus: Yurakcha IconButton (Favorite <-> FavoriteBorder)
            IconButton(onClick = onFavoriteClick) {
                Icon(
                    imageVector = if (kitob.isFavorite) {
                        Icons.Filled.Favorite
                    } else {
                        Icons.Outlined.FavoriteBorder
                    },
                    contentDescription = if (kitob.isFavorite) {
                        "Sevimlilardan olib tashlash"
                    } else {
                        "Sevimlilarga qo‘shish"
                    },
                    tint = if (kitob.isFavorite) {
                        MaterialTheme.colorScheme.error
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    }
                )
            }
        }
    }
}

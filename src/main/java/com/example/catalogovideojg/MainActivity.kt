package com.example.catalogovideojg

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.catalogovideojg.R

// ==========================================
// 1. ACTIVIDAD PRINCIPAL (MOTOR DE LA APP)
// ==========================================
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    GameListScreen()
                }
            }
        }
    }
}

// ==========================================
// 2. MODELO DE DATOS (DATA CLASS) & LISTA
// ==========================================
data class Game(
    val title: String,
    val platform: String,
    val imageRes: Int
)

fun getMockGames(): List<Game> {
    return listOf(
        Game("The Legend of Zelda: Tears of the Kingdom", "Nintendo Switch", R.drawable.zelda),
        Game("Elden Ring", "PS5 / Xbox Series X / PC", R.drawable.elden_ring),
        Game("God of War Ragnarök", "PlayStation 5", R.drawable.god_of_war),
        Game("Cyberpunk 2077", "PC / PS5 / Xbox", R.drawable.cyberpunk),
        Game("Red Dead Redemption 2", "PS4 / Xbox One / PC", R.drawable.rdr2),
        Game("Grand Theft Auto VI", "PS5 / Xbox Series X", R.drawable.gta6),
        Game("Hades II", "PC / Consolas", R.drawable.hades2),
        Game("Spider-Man 2", "PlayStation 5", R.drawable.spiderman2),
        Game("Final Fantasy VII Rebirth", "PlayStation 5", R.drawable.ff7),
        Game("Resident Evil 4 Remake", "Multiplataforma", R.drawable.re4)
    )
}

// ==========================================
// 3. PANTALLA PRINCIPAL (LAZYCOLUMN)
// ==========================================
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameListScreen() {
    val games = getMockGames()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mi Catálogo de Juegos", style = MaterialTheme.typography.titleLarge) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(games) { game ->
                GameCard(game = game)
            }
        }
    }
}

// ==========================================
// 4. DISEÑO DE LA TARJETA (CARD)
// ==========================================
@Composable
fun GameCard(game: Game) {
    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .height(110.dp),
        shape = RoundedCornerShape(topStart = 24.dp, bottomEnd = 24.dp),
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = game.imageRes),
                contentDescription = "Portada de ${game.title}",
                modifier = Modifier
                    .width(100.dp)
                    .fillMaxHeight(),
                contentScale = ContentScale.Crop
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = game.title,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = game.platform,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}
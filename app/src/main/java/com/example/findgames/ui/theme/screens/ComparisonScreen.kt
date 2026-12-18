package com.example.findgames.ui.theme.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.findgames.data.Game
import com.example.findgames.ui.theme.FindGamesViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComparisonScreen(
    game: Game,
    viewModel: FindGamesViewModel,
    onBack: () -> Unit
) {
    val specs by viewModel.pcSpecs.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Сравнение", fontWeight = FontWeight.SemiBold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Назад")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(20.dp)
        ) {
            Text(
                text = game.name,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Сравнение ваших характеристик с требованиями игры",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
            )

            Spacer(modifier = Modifier.height(24.dp))

            ComparisonCard("Видеокарта", specs.gpu.ifBlank { "не указано" }, game.minGpu)
            Spacer(modifier = Modifier.height(12.dp))

            ComparisonCard("Процессор", specs.cpu.ifBlank { "не указано" }, game.minCpu)
            Spacer(modifier = Modifier.height(12.dp))

            ComparisonCard("Оперативная память", specs.ram.ifBlank { "не указано" }, game.minRam)
            Spacer(modifier = Modifier.height(12.dp))

            ComparisonCard("Накопитель", specs.storage.ifBlank { "не указано" }, game.minStorage)
        }
    }
}

@Composable
private fun ComparisonCard(title: String, yours: String, required: String) {
    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(text = "Ваша:  $yours")
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = "Нужно: $required")
        }
    }
}
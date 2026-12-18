
package com.example.findgames.ui.theme.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.findgames.data.Compatibility
import com.example.findgames.data.Game
import com.example.findgames.ui.theme.FindGamesViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameCardScreen(
    game: Game,
    viewModel: FindGamesViewModel,
    onCompare: () -> Unit,
    onBack: () -> Unit
) {
    val compatibility = viewModel.getCompatibility(game)

    val statusColor = when (compatibility) {
        Compatibility.WILL_RUN -> Color(0xFF2E7D32)
        Compatibility.WONT_RUN -> Color(0xFFC62828)
        Compatibility.UNKNOWN -> Color.Gray
    }

    val statusText = when (compatibility) {
        Compatibility.WILL_RUN -> "Запустится"
        Compatibility.WONT_RUN -> "Не запустится"
        Compatibility.UNKNOWN -> "Укажите характеристики ПК"
    }

    val statusIcon = when (compatibility) {
        Compatibility.WILL_RUN -> "✓"
        Compatibility.WONT_RUN -> "✗"
        Compatibility.UNKNOWN -> "?"
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(game.name) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Назад"
                        )
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = game.imageRes),
                contentDescription = game.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(240.dp)
                    .clip(RoundedCornerShape(20.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = game.name,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(28.dp))

            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = statusColor.copy(alpha = 0.15f)
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .padding(24.dp)
                        .fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = statusIcon,
                        fontSize = 56.sp,
                        fontWeight = FontWeight.Bold,
                        color = statusColor
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = statusText,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = statusColor
                    )
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            Button(
                onClick = onCompare,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text(
                    text = "Сравнить характеристики",
                    fontSize = 16.sp
                )
            }
        }
    }
}

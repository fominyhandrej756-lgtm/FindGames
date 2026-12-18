package com.example.findgames.ui.theme.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.findgames.data.PcSpecs
import com.example.findgames.ui.theme.FindGamesViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PcSpecsScreen(
    viewModel: FindGamesViewModel,
    onBack: () -> Unit
) {
    val specs by viewModel.pcSpecs.collectAsState()

    var selectedGpu by remember { mutableStateOf(specs.gpu) }
    var selectedCpu by remember { mutableStateOf(specs.cpu) }
    var selectedRam by remember { mutableStateOf(specs.ram) }
    var selectedStorage by remember { mutableStateOf(specs.storage) }

    val gpuList = listOf(
        "RTX 4090", "RTX 4080", "RTX 4070 Ti", "RTX 4070", "RTX 4060 Ti", "RTX 4060",
        "RTX 3090", "RTX 3080", "RTX 3070", "RTX 3060 Ti", "RTX 3060",
        "RTX 2080 Ti", "RTX 2070", "RTX 2060",
        "GTX 1660 Ti", "GTX 1660", "GTX 1650",
        "GTX 1080 Ti", "GTX 1070", "GTX 1060", "GTX 1050 Ti",
        "RX 7900 XTX", "RX 7900 XT", "RX 7800 XT", "RX 7700 XT", "RX 7600",
        "RX 6900 XT", "RX 6800 XT", "RX 6700 XT", "RX 6600",
        "Intel UHD", "Intel Iris Xe"
    )

    val cpuList = listOf(
        "Intel Core i9-14900K", "Intel Core i9-13900K",
        "Intel Core i7-14700K", "Intel Core i7-13700K",
        "Intel Core i5-14600K", "Intel Core i5-13600K", "Intel Core i5-12400",
        "Intel Core i5-11400", "Intel Core i5-10400", "Intel Core i3-12100",
        "AMD Ryzen 9 7950X", "AMD Ryzen 9 7900X",
        "AMD Ryzen 7 7800X3D", "AMD Ryzen 7 7700",
        "AMD Ryzen 5 7600", "AMD Ryzen 5 5600", "AMD Ryzen 5 5500", "AMD Ryzen 5 3600"
    )

    val ramList = listOf("4 GB", "8 GB", "16 GB", "32 GB", "64 GB")
    val storageList = listOf("HDD 500 GB", "HDD 1 TB", "SSD 256 GB", "SSD 512 GB", "SSD 1 TB", "SSD 2 TB")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Характеристики ПК", fontWeight = FontWeight.SemiBold) },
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
                text = "Выберите ваше железо",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
            )

            Spacer(modifier = Modifier.height(20.dp))

            DropdownSelector("Видеокарта", gpuList, selectedGpu) { selectedGpu = it }
            Spacer(modifier = Modifier.height(14.dp))

            DropdownSelector("Процессор", cpuList, selectedCpu) { selectedCpu = it }
            Spacer(modifier = Modifier.height(14.dp))

            DropdownSelector("Оперативная память", ramList, selectedRam) { selectedRam = it }
            Spacer(modifier = Modifier.height(14.dp))

            DropdownSelector("Накопитель", storageList, selectedStorage) { selectedStorage = it }

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = {
                    viewModel.updatePcSpecs(
                        PcSpecs(
                            gpu = selectedGpu,
                            cpu = selectedCpu,
                            ram = selectedRam,
                            storage = selectedStorage
                        )
                    )
                    onBack()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text("Сохранить", style = MaterialTheme.typography.titleMedium)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DropdownSelector(
    label: String,
    items: List<String>,
    selected: String,
    onSelected: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = it }
    ) {
        OutlinedTextField(
            value = selected.ifBlank { "Не выбрано" },
            onValueChange = {},
            readOnly = true,
            label = { Text(label) },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier
                .menuAnchor()
                .fillMaxWidth()
        )

        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            items.forEach { item ->
                DropdownMenuItem(
                    text = { Text(item) },
                    onClick = {
                        onSelected(item)
                        expanded = false
                    }
                )
            }
        }
    }
}
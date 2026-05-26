package com.example.task6module6.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.task6module6.domain.model.Prize
import com.example.task6module6.presentation.viewmodel.PrizeDetailUiState
import com.example.task6module6.presentation.viewmodel.PrizeDetailViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PrizeDetailScreen(
    onBack: () -> Unit,
    viewModel: PrizeDetailViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Детали премии") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Назад")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding)) {
            when (val state = uiState) {
                is PrizeDetailUiState.Loading -> CircularProgressIndicator(Modifier.align(Alignment.Center))
                is PrizeDetailUiState.Error -> Column(
                    Modifier.align(Alignment.Center),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Ошибка: ${state.message}", color = MaterialTheme.colorScheme.error)
                    Spacer(Modifier.height(16.dp))
                    Button(onClick = { viewModel.load() }) { Text("Повторить") }
                }
                is PrizeDetailUiState.Success -> PrizeDetail(prize = state.prize)
            }
        }
    }
}

@Composable
fun PrizeDetail(prize: Prize) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            AssistChip(onClick = {}, label = { Text(prize.year.toString()) })
            AssistChip(onClick = {}, label = { Text(prize.categoryFullName) })
        }

        if (prize.motivation.isNotEmpty()) {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text("Обоснование", style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary)
                    Spacer(Modifier.height(4.dp))
                    Text(prize.motivation, style = MaterialTheme.typography.bodyMedium)
                }
            }
        }

        if (prize.prizeAmount > 0) {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text("Размер премии", style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary)
                    Spacer(Modifier.height(4.dp))
                    Text(
                        "${"%,d".format(prize.prizeAmount)} SEK",
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }
        }

        if (prize.laureates.isNotEmpty()) {
            Text("Лауреаты (${prize.laureates.size})", style = MaterialTheme.typography.titleMedium)
            prize.laureates.forEach { laureate ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(laureate.fullName, style = MaterialTheme.typography.bodyLarge)
                        if (prize.laureates.size > 1) {
                            Text("Доля: ${laureate.portion}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary)
                        }
                        if (laureate.motivation.isNotEmpty()) {
                            Spacer(Modifier.height(4.dp))
                            Text(laureate.motivation,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }
        }
    }
}

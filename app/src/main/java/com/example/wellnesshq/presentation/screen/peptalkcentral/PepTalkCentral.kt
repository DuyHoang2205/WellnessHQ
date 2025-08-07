package com.example.wellnesshq.presentation.screen.peptalkcentral

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.wellnesshq.domain.model.Quote
import com.example.wellnesshq.ui.components.MemeCardButton

@Composable
fun PepTalkCentral(
    navController: NavHostController,
    viewModel: PepTalkCentralViewModel = viewModel()
) {
    val quotes  by viewModel.quotes.collectAsState()
    val loading by viewModel.loading.collectAsState()
    val error   by viewModel.error.collectAsState()

    Column(
        Modifier.fillMaxSize().padding(24.dp)
    ) {
        Text("💬 PepTalk Central", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(16.dp))

        when {
            loading ->
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            error != null ->
                Column(
                    Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text("Error: $error", color = MaterialTheme.colorScheme.error)
                    Spacer(Modifier.height(8.dp))
                    Button({ viewModel.fetch() }) { Text("Retry") }
                }
            else ->
                LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(quotes) { q -> QuoteCard(q) }
                }
        }

        Spacer(Modifier.height(24.dp))
        MemeCardButton("📍 GeoSense") { navController.navigate("geo") }
    }
}

@Composable
private fun QuoteCard(q: Quote) {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp)) {
            Text(q.text, style = MaterialTheme.typography.bodyLarge)
            Spacer(Modifier.height(8.dp))
            Text("- ${q.author}", style = MaterialTheme.typography.bodySmall)
        }
    }
}
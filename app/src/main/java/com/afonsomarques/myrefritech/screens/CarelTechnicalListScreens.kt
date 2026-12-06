package com.afonsomarques.myrefritech.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.BorderStroke
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CarelEasyAlarmsScreen(onBackClick: () -> Unit) {
    TechnicalListScreen(
        title = "Alarmes CAREL Easy",
        subtitle = "Consulte o código, a identificação e a causa resumida.",
        onBackClick = onBackClick
    ) {
        items(carelEasyAlarms) { alarm ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.medium,
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant,
                    contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                ),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.Top) {
                    Text(alarm.code, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Spacer(Modifier.width(16.dp))
                    Column {
                        Text(alarm.name, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        Text(alarm.description, fontSize = 14.sp)
                    }
                }
            }
        }
    }
}

@Composable
fun CarelEasyParametersScreen(onBackClick: () -> Unit) {
    TechnicalListScreen(
        title = "Parâmetros CAREL Easy",
        subtitle = "Consulte os principais parâmetros por categoria.",
        onBackClick = onBackClick
    ) {
        carelEasyParameterCategories.forEach { category ->
            item {
                Text(category.title, fontSize = 19.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 12.dp))
            }
            items(category.parameters) { parameter ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.medium,
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant,
                        contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                    ),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.Top) {
                        Text(parameter.code, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        Spacer(Modifier.width(16.dp))
                        Column {
                            Text(parameter.name, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                            Text(parameter.description, fontSize = 14.sp)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun TechnicalListScreen(
    title: String,
    subtitle: String,
    onBackClick: () -> Unit,
    content: androidx.compose.foundation.lazy.LazyListScope.() -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(title, fontSize = 24.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
        Text(subtitle, fontSize = 16.sp, textAlign = TextAlign.Center, modifier = Modifier.padding(top = 12.dp, bottom = 16.dp))
        LazyColumn(
            modifier = Modifier.weight(1f).fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            content = content
        )
        Button(onClick = onBackClick, modifier = Modifier.fillMaxWidth().padding(top = 16.dp)) {
            Text("Voltar")
        }
    }
}

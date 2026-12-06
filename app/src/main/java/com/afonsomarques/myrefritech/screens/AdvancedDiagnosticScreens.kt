package com.afonsomarques.myrefritech.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.afonsomarques.myrefritech.AdvancedModule
import com.afonsomarques.myrefritech.DiagnosticCheck
import com.afonsomarques.myrefritech.sharing.InvestigationShareButton
import com.afonsomarques.myrefritech.sharing.InvestigationShareData

@Composable
fun AdvancedSymptomScreen(module: AdvancedModule, onBackClick: () -> Unit, onSymptomSelected: (Int) -> Unit, onFullScanClick: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = module.title,
            modifier = Modifier.semantics { heading() },
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(12.dp))
        Text("Selecione a condição observada.", fontSize = 16.sp, textAlign = TextAlign.Center)
        Spacer(Modifier.height(16.dp))
        LazyColumn(Modifier.weight(1f).fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            itemsIndexed(module.symptoms) { index, symptom ->
                LightCard(onClick = { onSymptomSelected(index) }) {
                    Text(symptom.title, fontSize = 16.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
        Spacer(Modifier.height(12.dp))
        Button(onClick = onFullScanClick, modifier = Modifier.fillMaxWidth()) { Text("Varredura técnica completa") }
        Spacer(Modifier.height(12.dp))
        Button(onClick = onBackClick, modifier = Modifier.fillMaxWidth()) { Text("Voltar") }
    }
}

@Composable
fun AdvancedDiagnosisScreen(module: AdvancedModule, symptomIndex: Int, onBackClick: () -> Unit, onCauseSelected: (Int) -> Unit) {
    val symptom = module.symptoms.getOrNull(symptomIndex) ?: return
    var showCauses by remember { mutableStateOf(false) }
    Column(Modifier.fillMaxSize().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = "Investigação técnica",
            modifier = Modifier.semantics { heading() },
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(16.dp))
        Text("Sintoma selecionado:", fontSize = 16.sp)
        Spacer(Modifier.height(8.dp))
        Text(symptom.title, fontSize = 20.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
        Spacer(Modifier.height(24.dp))
        if (!showCauses) {
            Text(symptom.question, fontSize = 17.sp, textAlign = TextAlign.Center)
            Spacer(Modifier.height(16.dp))
            Button(onClick = { showCauses = true }, modifier = Modifier.fillMaxWidth()) { Text("Sim, prosseguir com a investigação") }
            Spacer(Modifier.height(12.dp))
            Button(onClick = { showCauses = true }, modifier = Modifier.fillMaxWidth()) { Text("Ainda não — revisar possíveis causas") }
            Spacer(Modifier.weight(1f))
        } else {
            Text("Possíveis causas a investigar", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(12.dp))
            LazyColumn(Modifier.weight(1f).fillMaxWidth()) {
                itemsIndexed(symptom.causes) { index, cause ->
                    LightCard(onClick = { onCauseSelected(index) }) {
                        Text(cause.title, fontSize = 16.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }
        Text("As causas são hipóteses técnicas. Confirme-as com medições e condições reais de operação.", fontSize = 14.sp, textAlign = TextAlign.Center)
        Spacer(Modifier.height(12.dp))
        Button(onClick = onBackClick, modifier = Modifier.fillMaxWidth()) { Text("Voltar") }
    }
}

@Composable
fun TechnicalCheckFlowScreen(
    title: String,
    checks: List<DiagnosticCheck>,
    shareData: InvestigationShareData,
    onBackClick: () -> Unit
) {
    val results = remember { mutableStateMapOf<Int, String>() }
    var showSummary by remember { mutableStateOf(false) }
    val statuses = listOf("Normal", "Anormalidade encontrada", "Não verificado")
    Column(Modifier.fillMaxSize().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = "Investigação da possível causa",
            modifier = Modifier.semantics { heading() },
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(16.dp))
        Text(title, fontSize = 20.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
        Spacer(Modifier.height(24.dp))
        if (!showSummary) {
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentPadding = PaddingValues(bottom = 20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                itemsIndexed(checks) { index, check ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(Modifier.padding(16.dp)) {
                            Text("${index + 1}. ${check.title}", fontSize = 17.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Spacer(Modifier.height(8.dp))
                            Text(check.description, fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Spacer(Modifier.height(12.dp))
                            Text("Resultado da verificação:", fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            statuses.forEach { status ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .selectable(
                                            selected = results[index] == status,
                                            role = Role.RadioButton,
                                            onClick = { results[index] = status }
                                        )
                                        .padding(vertical = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    RadioButton(
                                        selected = results[index] == status,
                                        onClick = null,
                                        colors = RadioButtonDefaults.colors(
                                            selectedColor = MaterialTheme.colorScheme.primary,
                                            unselectedColor = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    )
                                    Text(status, fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                        }
                    }
                }
                item { Button(onClick = { showSummary = true }, modifier = Modifier.fillMaxWidth()) { Text("Concluir verificações") } }
            }
        } else {
            val abnormal = results.values.count { it == "Anormalidade encontrada" }
            val normal = results.values.count { it == "Normal" }
            val pending = checks.size - abnormal - normal
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentPadding = PaddingValues(top = 4.dp, bottom = 24.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Text("Resumo da investigação", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(12.dp))
                    Text("Verificações normais: ${normal}")
                    Text("Anormalidades encontradas: ${abnormal}")
                    Text("Não verificadas: ${pending}")
                    Spacer(Modifier.height(16.dp))
                    Text("Detalhamento dos resultados", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                }
                itemsIndexed(checks) { index, check ->
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp)
                    ) {
                        Text(check.title, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(6.dp))
                        Text(results[index] ?: "Não verificado")
                    }
                    HorizontalDivider()
                }
                item {
                    Spacer(Modifier.height(12.dp))
                    Text("Recomendações para as anormalidades", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                }
                itemsIndexed(checks) { index, check ->
                    if (results[index] == "Anormalidade encontrada") {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = MaterialTheme.shapes.medium,
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surfaceVariant
                            ),
                            border = BorderStroke(
                                width = 1.dp,
                                color = MaterialTheme.colorScheme.outlineVariant
                            )
                        ) {
                            Column(Modifier.padding(16.dp)) {
                                Text(
                                    check.title,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Spacer(Modifier.height(8.dp))
                                check.recommendedActions.forEach { action ->
                                    Text(
                                        "• ${action}",
                                        fontSize = 14.sp,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.padding(vertical = 3.dp)
                                    )
                                }
                            }
                        }
                    }
                }
                if (abnormal == 0) {
                    item {
                        Text(
                            "Nenhuma anormalidade foi registrada nas verificações realizadas. Isso não significa necessariamente que o equipamento esteja livre de falhas.",
                            fontSize = 14.sp
                        )
                    }
                }
            }
        }
        Spacer(Modifier.height(12.dp))
        InvestigationShareButton(shareData = shareData)
        Spacer(Modifier.height(12.dp))
        Button(onClick = onBackClick, modifier = Modifier.fillMaxWidth()) { Text("Voltar") }
    }
}

@Composable
private fun LightCard(onClick: () -> Unit, content: @Composable () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp)
            .clickable(
                role = Role.Button,
                onClick = onClick
            ),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) { content() }
            Spacer(Modifier.width(8.dp))
            Text(
                text = "›",
                modifier = Modifier.clearAndSetSemantics { },
                fontSize = 30.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

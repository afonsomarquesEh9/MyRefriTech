package com.afonsomarques.myrefritech.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.afonsomarques.myrefritech.BuildConfig
import com.afonsomarques.myrefritech.ui.components.AppInformationCard
import com.afonsomarques.myrefritech.ui.components.AppSecondaryButton

@Composable
fun AboutScreen(
    onBackClick: () -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxWidth(),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Column {
                Text(
                    text = "Sobre o aplicativo",
                    modifier = Modifier.semantics { heading() },
                    style = MaterialTheme.typography.headlineSmall
                )
                Spacer(modifier = Modifier.size(8.dp))
                Text(
                    text = "MyRefriTech",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = "Versão ${BuildConfig.VERSION_NAME}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        item {
            InformationCard(
                title = "Finalidade",
                text = "O MyRefriTech auxilia profissionais de refrigeração comercial na investigação guiada de falhas, apresentando sintomas, possíveis causas e verificações técnicas."
            )
        }

        item {
            InformationCard(
                title = "Desenvolvimento acadêmico",
                text = "Aplicativo desenvolvido como parte da Atividade Extensionista II do curso de Análise e Desenvolvimento de Sistemas da UNINTER."
            )
        }

        item {
            InformationCard(
                title = "Aviso importante",
                text = "As orientações deste aplicativo são uma ferramenta de apoio ao diagnóstico técnico. Elas não substituem a avaliação de um profissional qualificado, o manual do fabricante nem os procedimentos de segurança aplicáveis."
            )
        }

        item {
            AppSecondaryButton(
                text = "Voltar",
                onClick = onBackClick
            )
        }
    }
}

@Composable
private fun InformationCard(
    title: String,
    text: String
) {
    AppInformationCard {
        Text(
            text = title,
            modifier = Modifier.semantics { heading() },
            style = MaterialTheme.typography.titleMedium
        )
        Spacer(modifier = Modifier.size(8.dp))
        Text(
            text = text,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

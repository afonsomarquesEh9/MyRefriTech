package com.afonsomarques.myrefritech.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.afonsomarques.myrefritech.R
import com.afonsomarques.myrefritech.ui.components.AppPrimaryButton

@Composable
fun HomeScreen(
    onDiagnosticClick: () -> Unit,
    onControllersClick: () -> Unit,
    onTechnicalLibraryClick: () -> Unit,
    onRefrigerantRulerClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Spacer(modifier = Modifier.height(8.dp))

        Image(
            painter = painterResource(id = R.mipmap.ic_launcher_foreground),
            contentDescription = "Logotipo MyRefriTech",
            modifier = Modifier
                .fillMaxWidth(0.58f)
                .heightIn(min = 120.dp, max = 200.dp),
            contentScale = ContentScale.Fit
        )

        Text(
            text = "Assistente Técnico de Refrigeração Comercial",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.secondary,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(12.dp))

        AppPrimaryButton(
            text = "Diagnóstico guiado",
            onClick = onDiagnosticClick
        )

        AppPrimaryButton(
            text = "Controladores",
            onClick = onControllersClick
        )

        AppPrimaryButton(
            text = "Biblioteca técnica",
            onClick = onTechnicalLibraryClick
        )

        AppPrimaryButton(
            text = "Régua de refrigerantes",
            onClick = onRefrigerantRulerClick
        )
    }
}

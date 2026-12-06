package com.afonsomarques.myrefritech.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.afonsomarques.myrefritech.ui.components.AppInformationCard
import com.afonsomarques.myrefritech.ui.components.AppSecondaryButton
import com.afonsomarques.myrefritech.ui.theme.ThemePreference

@Composable
fun SettingsScreen(
    themePreference: ThemePreference,
    isTextEnlarged: Boolean,
    onThemePreferenceChange: (ThemePreference) -> Unit,
    onTextEnlargedChange: (Boolean) -> Unit,
    onRestoreDefaults: () -> Unit,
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
                    text = "Configurações",
                    modifier = Modifier.semantics { heading() },
                    style = MaterialTheme.typography.headlineSmall
                )
                Spacer(modifier = Modifier.size(8.dp))
                Text(
                    text = "Personalize a aparência do aplicativo conforme a sua preferência.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        item {
            AppInformationCard {
                Text(
                    text = "Tema",
                    modifier = Modifier.semantics { heading() },
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(modifier = Modifier.size(8.dp))
                ThemeOption(
                    title = "Padrão do sistema",
                    description = "Acompanha a aparência configurada no Android.",
                    selected = themePreference == ThemePreference.SYSTEM,
                    onClick = { onThemePreferenceChange(ThemePreference.SYSTEM) }
                )
                ThemeOption(
                    title = "Tema claro",
                    description = "Usa cores claras em todas as telas.",
                    selected = themePreference == ThemePreference.LIGHT,
                    onClick = { onThemePreferenceChange(ThemePreference.LIGHT) }
                )
                ThemeOption(
                    title = "Tema escuro",
                    description = "Usa cores escuras em todas as telas.",
                    selected = themePreference == ThemePreference.DARK,
                    onClick = { onThemePreferenceChange(ThemePreference.DARK) }
                )
            }
        }

        item {
            AppInformationCard {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .toggleable(
                            value = isTextEnlarged,
                            role = Role.Switch,
                            onValueChange = onTextEnlargedChange
                        ),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Ampliar textos",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Spacer(modifier = Modifier.size(4.dp))
                        Text(
                            text = "Aplica uma ampliação moderada sem substituir o tamanho de fonte definido no Android.",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                    Spacer(modifier = Modifier.size(12.dp))
                    Switch(
                        checked = isTextEnlarged,
                        onCheckedChange = null
                    )
                }
            }
        }

        item {
            AppSecondaryButton(
                text = "Restaurar configurações padrão",
                onClick = onRestoreDefaults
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
private fun ThemeOption(
    title: String,
    description: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(
                role = Role.RadioButton,
                onClick = onClick
            ),
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(
            selected = selected,
            onClick = null
        )
        Spacer(modifier = Modifier.size(12.dp))
        Column {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Medium
            )
            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

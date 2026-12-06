package com.afonsomarques.myrefritech.sharing

import android.content.Context
import android.content.Intent
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.afonsomarques.myrefritech.DiagnosticCheck

data class InvestigationShareData(
    val equipment: String,
    val symptom: String?,
    val possibleCause: String,
    val checks: List<DiagnosticCheck>,
    val isFullScan: Boolean = false
)

fun buildInvestigationShareText(data: InvestigationShareData): String = buildString {
    appendLine("MyRefriTech — Investigação técnica")
    appendLine()
    appendLine("Equipamento: ${data.equipment}")

    data.symptom?.takeIf { it.isNotBlank() }?.let { symptom ->
        appendLine("Sintoma apresentado: $symptom")
    }

    if (data.isFullScan) {
        appendLine("Investigação: ${data.possibleCause}")
    } else {
        appendLine("Possível causa em investigação: ${data.possibleCause}")
    }
    appendLine()
    appendLine("Verificações e orientações técnicas recomendadas:")

    if (data.checks.isEmpty()) {
        appendLine("• Continue a investigação guiada no MyRefriTech e confirme as condições reais de operação antes de qualquer conclusão.")
    } else {
        data.checks.forEachIndexed { index, check ->
            appendLine()
            appendLine("${index + 1}. ${check.title}")
            appendLine(check.description)
            check.recommendedActions.forEach { action ->
                appendLine("• $action")
            }
        }
    }

    appendLine()
    appendLine("Importante: esta investigação apresenta hipóteses técnicas e não confirma uma causa. Realize medições, siga o manual do fabricante e respeite os procedimentos de segurança aplicáveis.")
    appendLine()
    append("Gerado pelo MyRefriTech.")
}

fun shareInvestigation(
    context: Context,
    data: InvestigationShareData
) {
    val sendIntent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, buildInvestigationShareText(data))
    }

    context.startActivity(
        Intent.createChooser(
            sendIntent,
            "Compartilhar investigação técnica"
        )
    )
}

@Composable
fun InvestigationShareButton(
    shareData: InvestigationShareData,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    Button(
        onClick = { shareInvestigation(context, shareData) },
        modifier = modifier.fillMaxWidth()
    ) {
        Text("Compartilhar investigação")
    }
}

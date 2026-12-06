package com.afonsomarques.myrefritech.screens


import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme


@Composable
fun DiagnosisScreen(
    symptom: String,
    onBackClick: () -> Unit,
    onCauseSelected: (String) -> Unit,
    onFullScanClick: () -> Unit
) {
    val possibleCauses = when (symptom) {

        "Ausência de ventilação ou baixa vazão de ar" -> listOf(
            "Motores de ventilação inoperantes",
            "Evaporador bloqueado ou com excesso de gelo",
            "Colméias/grelhas de insuflamento obstruídas",
            "Motores com rotação abaixo do padrão",
            "Módulo de ventilação montado incorretamente",
            "Defletor ou direcionador de ar acima do evaporador ausente ou instalado incorretamente",
            "Hélices avariadas ou com ângulo e montagem incorreta"
        )

        "Temperatura de insuflamento elevada" -> listOf(
            "Baixa capacidade de refrigeração do evaporador",
            "Vazão de refrigerante insuficiente no evaporador",
            "Evaporador com excesso de gelo",
            "Válvula de expansão com funcionamento inadequado",
            "Temperatura de evaporação elevada",
            "Ar de retorno com temperatura excessivamente elevada",
            "Sensores de temperatura com leitura incorreta",
            "Presença excessiva de óleo no evaporador",
            "Filtro secador saturado (se houver)",
            "Baixo nível de fluido líquido no tanque"
        )

        "Congelamento/bloqueio do evaporador ou obstrução da passagem do ar" -> listOf(
            "Formação excessiva de gelo no evaporador",
            "Colmeias de insuflamento obstruídas por sujeira ou resíduos",



        )

        "Temperatura de insuflamento oscilando" -> listOf(
            "Sensor de temperatura com leitura instável ou incorreta",
            "Controlador eletrônico com parâmetros de controle inadequados",
            "Válvula de expansão com funcionamento instável (hunting)",
            "Oscilação da pressão de evaporação",
            "Variação frequente da capacidade frigorífica do rack",
            "Controle de capacidade dos compressores provocando oscilações na sucção",
            "Ventiladores do evaporador com funcionamento intermitente",
            "Ciclos de degelo interferindo na temperatura de insuflamento",
            "Variação excessiva da carga térmica no equipamento",
            "Infiltração intermitente de ar externo"
        )

        "O balcão não refrigera" -> listOf(
            "Bobina da válvula solenoide avariada",
            "Válvula solenoide com falha mecânica",
            "Obstrução do filtro secador ou distribuidor",
            "Avaria da válvula de expansão",
            "Controlador eletrônico avariado",
            "Sensor de temperatura avariado",
            "Setpoint incorreto",
            "Falha de alimentação da bobina solenoide",
            "Falha na válvula KVP, quando aplicável",
            "Problemas elétricos ou de comando"
        )

        // Disjuntor desarmando intermitentemente
        "Disjuntor desarmando intermitentemente" -> listOf(
            "Sobrecarga elétrica no circuito",
            "Motor de ventilação com falha elétrica intermitente",
            "Curto-circuito intermitente na instalação elétrica",
            "Fuga de corrente para aterramento",
            "Conexões elétricas frouxas ou oxidadas",
            "Disjuntor com defeito ou desgaste interno",
            "Oscilação ou desequilíbrio da tensão de alimentação",
            "Resistência elétrica do sistema de degelo com falha",
            "Dimensionamento inadequado da proteção elétrica"
        )

        else -> emptyList()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = "Investigação técnica",
            modifier = Modifier.semantics { heading() },
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Sintoma selecionado:",
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = symptom,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Possíveis causas a investigar",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        if (possibleCauses.isNotEmpty()) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                itemsIndexed(possibleCauses) { _, cause ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 5.dp)
                            .clickable(
                                role = Role.Button,
                                onClick = { onCauseSelected(cause) }
                            ),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant
                        ),
                        border = BorderStroke(
                            width = 1.dp,
                            color = MaterialTheme.colorScheme.outlineVariant
                        ),
                        elevation = CardDefaults.cardElevation(
                            defaultElevation = 2.dp
                        )
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = cause,
                                fontSize = 16.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.weight(1f)
                            )

                            Spacer(modifier = Modifier.width(8.dp))

                            Text(
                                text = "›",
                                modifier = Modifier.clearAndSetSemantics { },
                                fontSize = 30.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = onFullScanClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = "Varredura Técnica Completa")
            }
        } else {
            Text(
                text = "A investigação deste sintoma será disponibilizada em uma próxima etapa.",
                fontSize = 16.sp,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(16.dp))
        }

        Text(
            text = "Estas são hipóteses iniciais, não um diagnóstico definitivo. Confirme as condições do equipamento antes de concluir a investigação.",
            fontSize = 14.sp,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = onBackClick,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            )
        ) {
            Text("Voltar")
        }
    }
}


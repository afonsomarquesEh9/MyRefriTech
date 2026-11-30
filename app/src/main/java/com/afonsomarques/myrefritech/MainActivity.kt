package com.afonsomarques.myrefritech

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.afonsomarques.myrefritech.ui.theme.MyRefriTechTheme
import com.afonsomarques.myrefritech.screens.HomeScreen
import com.afonsomarques.myrefritech.screens.SymptomScreen
import com.afonsomarques.myrefritech.screens.DiagnosisScreen
import android.net.Uri
import com.afonsomarques.myrefritech.screens.InvestigationScreen
import com.afonsomarques.myrefritech.screens.ControllerScreen
import com.afonsomarques.myrefritech.screens.PdfViewerScreen
import com.afonsomarques.myrefritech.screens.CarelEasyReferenceScreen
import com.afonsomarques.myrefritech.screens.CarelEasyAlarmsScreen
import com.afonsomarques.myrefritech.screens.CarelEasyParametersScreen
import com.afonsomarques.myrefritech.screens.CarelEasyParameterAccessScreen
import com.afonsomarques.myrefritech.screens.AdvancedSymptomScreen
import com.afonsomarques.myrefritech.screens.AdvancedDiagnosisScreen
import com.afonsomarques.myrefritech.screens.TechnicalCheckFlowScreen
import androidx.compose.foundation.Image
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.runtime.LaunchedEffect
import kotlinx.coroutines.delay
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            MyRefriTechTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = MaterialTheme.colorScheme.background,
                    contentColor = MaterialTheme.colorScheme.onBackground
                ) { innerPadding ->

                    val navController = rememberNavController()

                    NavHost(
                        navController = navController,
                        startDestination = "splash",
                        modifier = Modifier.padding(innerPadding)
                    ) {

                        composable("splash") {
                            SplashScreen(
                                onFinished = {
                                    navController.navigate("home") {
                                        popUpTo("splash") {
                                            inclusive = true
                                        }
                                    }
                                }
                            )
                        }

                        composable("home") {
                            HomeScreen(
                                onDiagnosticClick = {
                                    navController.navigate("equipment")
                                },
                                onControllersClick = {
                                    navController.navigate("controllers")
                                }
                            )
                        }


                        composable("equipment") {
                            EquipmentScreen(
                                onBackClick = {
                                    navController.popBackStack()
                                },
                                onEquipmentSelected = { equipment ->
                                    when (equipment) {
                                        "Sistema Rack" ->
                                            navController.navigate("rack")

                                        "Balcão expositor de resfriados",
                                        "Balcão expositor de congelados" ->
                                            navController.navigate("symptoms/${Uri.encode(equipment)}")

                                        "Câmara fria" ->
                                            navController.navigate("refrigeration/${Uri.encode(equipment)}")

                                        else ->
                                            navController.navigate("unavailable")
                                    }
                                }
                            )
                        }


                        composable("rack") {
                            val module = advancedModuleById("rack")
                            AdvancedSymptomScreen(
                                module = module,
                                onBackClick = { navController.popBackStack() },
                                onSymptomSelected = { symptomIndex ->
                                    navController.navigate("advanced_diagnosis/${module.id}/${symptomIndex}")
                                },
                                onFullScanClick = {
                                    navController.navigate("advanced_scan/${module.id}")
                                }
                            )
                        }


                        composable("refrigeration/{equipment}") { backStackEntry ->

                            val equipment = backStackEntry.arguments?.getString("equipment")
                                ?: "Equipamento não informado"

                            RefrigerationScreen(
                                equipment = equipment,
                                onBackClick = {
                                    navController.popBackStack()
                                },
                                onFrozenSelected = {
                                    navController.navigate("advanced_symptoms/frozen_room")
                                },
                                onChilledSelected = {
                                    navController.navigate("advanced_symptoms/chilled_room")
                                }
                            )
                        }


                        composable("symptoms/{equipment}") { backStackEntry ->

                            val equipment = backStackEntry.arguments
                                ?.getString("equipment")
                                ?: "Equipamento não informado"

                            SymptomScreen(
                                equipment = equipment,
                                onBackClick = {
                                    navController.popBackStack()
                                },
                                onSymptomSelected = { symptom ->

                                    if (symptom == "Alarme no controlador eletrônico") {

                                        navController.navigate("controllers")

                                    } else {

                                        navController.getBackStackEntry("symptoms/{equipment}")
                                            .savedStateHandle
                                            .set("selected_symptom", symptom)

                                        navController.getBackStackEntry("symptoms/{equipment}")
                                            .savedStateHandle
                                            .set("selected_equipment", equipment)

                                        navController.navigate("diagnosis")
                                    }
                                }


                            )
                        }

                        composable("controllers") {
                            ControllerScreen(
                                onBackClick = {
                                    navController.popBackStack()
                                },
                                onControllerSelected = {
                                    navController.navigate("carel_easy")
                                }
                            )
                        }

                        composable("carel_easy") {
                            CarelEasyReferenceScreen(
                                onBackClick = {
                                    navController.popBackStack()
                                },
                                onManualClick = {
                                    navController.navigate("pdf_manual")
                                },
                                onAlarmsClick = {
                                    navController.navigate("carel_easy_alarms")
                                },
                                onParametersClick = {
                                    navController.navigate("carel_easy_parameter_access")
                                }
                            )
                        }

                        composable("carel_easy_alarms") {
                            CarelEasyAlarmsScreen(
                                onBackClick = {
                                    navController.popBackStack()
                                }
                            )
                        }

                        composable("carel_easy_parameter_access") {
                            CarelEasyParameterAccessScreen(
                                onBackClick = {
                                    navController.popBackStack()
                                },
                                onContinueClick = {
                                    navController.navigate("carel_easy_parameters")
                                }
                            )
                        }

                        composable("carel_easy_parameters") {
                            CarelEasyParametersScreen(
                                onBackClick = {
                                    navController.popBackStack()
                                }
                            )
                        }

                        composable("pdf_manual") {
                            PdfViewerScreen(
                                onBackClick = {
                                    navController.popBackStack()
                                }
                            )
                        }


                        composable("advanced_symptoms/{moduleId}") { backStackEntry ->
                            val module = advancedModuleById(
                                backStackEntry.arguments?.getString("moduleId") ?: "rack"
                            )
                            AdvancedSymptomScreen(
                                module = module,
                                onBackClick = { navController.popBackStack() },
                                onSymptomSelected = { symptomIndex ->
                                    navController.navigate("advanced_diagnosis/${module.id}/${symptomIndex}")
                                },
                                onFullScanClick = {
                                    navController.navigate("advanced_scan/${module.id}")
                                }
                            )
                        }

                        composable("advanced_diagnosis/{moduleId}/{symptomIndex}") { backStackEntry ->
                            val module = advancedModuleById(
                                backStackEntry.arguments?.getString("moduleId") ?: "rack"
                            )
                            val symptomIndex = backStackEntry.arguments?.getString("symptomIndex")?.toIntOrNull() ?: 0
                            AdvancedDiagnosisScreen(
                                module = module,
                                symptomIndex = symptomIndex,
                                onBackClick = { navController.popBackStack() },
                                onCauseSelected = { causeIndex ->
                                    navController.navigate(
                                        "advanced_checks/${module.id}/${symptomIndex}/${causeIndex}"
                                    )
                                }
                            )
                        }

                        composable("advanced_checks/{moduleId}/{symptomIndex}/{causeIndex}") { backStackEntry ->
                            val module = advancedModuleById(
                                backStackEntry.arguments?.getString("moduleId") ?: "rack"
                            )
                            val symptomIndex = backStackEntry.arguments?.getString("symptomIndex")?.toIntOrNull() ?: 0
                            val causeIndex = backStackEntry.arguments?.getString("causeIndex")?.toIntOrNull() ?: 0
                            val cause = module.symptoms.getOrNull(symptomIndex)?.causes?.getOrNull(causeIndex)
                            if (cause != null) {
                                TechnicalCheckFlowScreen(
                                    title = cause.title,
                                    checks = cause.checks,
                                    onBackClick = { navController.popBackStack() }
                                )
                            }
                        }

                        composable("advanced_scan/{moduleId}") { backStackEntry ->
                            val module = advancedModuleById(
                                backStackEntry.arguments?.getString("moduleId") ?: "rack"
                            )
                            TechnicalCheckFlowScreen(
                                title = "Varredura técnica completa — ${module.title}",
                                checks = module.completeScan,
                                onBackClick = { navController.popBackStack() }
                            )
                        }

                        composable("diagnosis") {
                            val symptom = navController.getBackStackEntry("symptoms/{equipment}")
                                .savedStateHandle
                                .get<String>("selected_symptom")
                                ?: "Sintoma não informado"

                            DiagnosisScreen(
                                symptom = symptom,
                                onBackClick = {
                                    navController.popBackStack()
                                },
                                onCauseSelected = { cause ->
                                    // A causa permanece no SavedStateHandle da rota diagnosis,
                                    // de onde a tela seguinte a recupera.
                                    navController.currentBackStackEntry
                                        ?.savedStateHandle
                                        ?.set("selected_cause", cause)

                                    navController.navigate("investigation")
                                },
                                onFullScanClick = {
                                    navController.navigate("full_scan")
                                }
                            )
                        }

                        composable("investigation") {

                            val cause = navController.getBackStackEntry("diagnosis")
                                .savedStateHandle
                                .get<String>("selected_cause")
                                ?: "Causa não informada"

                            InvestigationScreen(
                                cause = cause,
                                onBackClick = {
                                    navController.popBackStack()
                                }
                            )
                        }


                        composable("full_scan") {
                            SimpleInfoScreen(
                                title = "Varredura Técnica Completa",
                                description = "A sequência completa de verificações técnicas será implementada em uma próxima etapa.",
                                onBackClick = {
                                    navController.popBackStack()
                                }
                            )
                        }


                        composable("unavailable") {
                            SimpleInfoScreen(
                                title = "Opção indisponível",
                                description = "Diferentes tipos de equipamentos "+
                                "ainda não estão disponíveis nessa versão do MyRefriTech",
                                onBackClick = {
                                    navController.popBackStack()
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}


@Composable
fun EquipmentScreen(
    onBackClick: () -> Unit,
    onEquipmentSelected: (String) -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),

        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Selecione o equipamento",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(24.dp))

        EquipmentButton("Sistema Rack", onEquipmentSelected)

        EquipmentButton("Balcão expositor de resfriados", onEquipmentSelected)

        EquipmentButton("Balcão expositor de congelados", onEquipmentSelected)

        EquipmentButton("Câmara fria", onEquipmentSelected)

        EquipmentButton("Outro equipamento", onEquipmentSelected)

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onBackClick
        ) {
            Text(text = "Voltar")
        }
    }
}

@Composable
fun EquipmentButton(
    name: String,
    onEquipmentSelected: (String) -> Unit
) {

    Button(
        onClick = {
            onEquipmentSelected(name)
        },
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {
        Text(text = name)
    }
}

@Composable
fun SimpleInfoScreen(
    title: String,
    description: String,
    onBackClick: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),

        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = title,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = description,
            fontSize = 16.sp,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onBackClick
        ) {
            Text(text = "Voltar")
        }
    }
}

@Composable
fun RefrigerationScreen(
    equipment: String,
    onBackClick: () -> Unit,
    onFrozenSelected: () -> Unit,
    onChilledSelected: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = equipment,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Selecione a aplicação da câmara fria.",
            fontSize = 16.sp,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onFrozenSelected,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Câmara de Produtos Congelados")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = onChilledSelected,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Câmara de Produtos Resfriados")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = onBackClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Voltar")
        }
    }
}

@Composable
fun SplashScreen(
    onFinished: () -> Unit
) {
    LaunchedEffect(Unit) {
        delay(3500)
        onFinished()
    }

    Image(
        painter = painterResource(id = R.drawable.splash_screen),
        contentDescription = "MyRefriTech - Diagnóstico em refrigeração comercial",
        modifier = Modifier.fillMaxSize(),
        contentScale = ContentScale.Crop
    )
}
package com.afonsomarques.myrefritech

import android.os.Build
import android.os.Bundle
import androidx.lifecycle.ViewModelProvider
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ScaffoldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.afonsomarques.myrefritech.settings.SettingsViewModel
import com.afonsomarques.myrefritech.settings.SettingsViewModelFactory
import com.afonsomarques.myrefritech.ui.theme.MyRefriTechTheme
import com.afonsomarques.myrefritech.ui.theme.ThemePreference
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
import com.afonsomarques.myrefritech.screens.AboutScreen
import com.afonsomarques.myrefritech.screens.SettingsScreen
import com.afonsomarques.myrefritech.sharing.InvestigationShareData
import com.afonsomarques.myrefritech.ui.components.AppNoticeDialog
import com.afonsomarques.myrefritech.ui.components.SnowfallBackground
import androidx.compose.foundation.Image
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.runtime.LaunchedEffect
import kotlinx.coroutines.delay
class MainActivity : ComponentActivity() {

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        WindowCompat.setDecorFitsSystemWindows(window, false)

        val settingsViewModel = ViewModelProvider(
            this,
            SettingsViewModelFactory(applicationContext)
        )[SettingsViewModel::class.java]

        setContent {
            val appSettings by settingsViewModel.settings.collectAsState()
            val isDarkTheme = when (appSettings.themePreference) {
                ThemePreference.SYSTEM -> isSystemInDarkTheme()
                ThemePreference.LIGHT -> false
                ThemePreference.DARK -> true
            }

            MyRefriTechTheme(
                themePreference = appSettings.themePreference,
                textScale = if (appSettings.isTextEnlarged) 1.15f else 1f
            ) {
                SnowfallBackground {
                    val navController = rememberNavController()
                val currentBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = currentBackStackEntry?.destination?.route
                val isSplashScreen = currentRoute == "splash"

                SideEffect {
                    WindowCompat.getInsetsController(window, window.decorView).apply {
                        isAppearanceLightStatusBars = !isDarkTheme && !isSplashScreen
                        isAppearanceLightNavigationBars = !isDarkTheme && !isSplashScreen
                    }
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                        window.statusBarColor = android.graphics.Color.TRANSPARENT
                        window.navigationBarColor = android.graphics.Color.TRANSPARENT
                        window.isStatusBarContrastEnforced = false
                        window.isNavigationBarContrastEnforced = false
                    }
                }

                var isNavigationMenuExpanded by remember { mutableStateOf(false) }
                var showDevelopmentNotice by remember { mutableStateOf(false) }
                var showTechnicalLibraryNotice by remember { mutableStateOf(false) }
                var showRefrigerantRulerNotice by remember { mutableStateOf(false) }
                val navigateToHome: () -> Unit = {
                    isNavigationMenuExpanded = false
                    if (!navController.popBackStack("home", inclusive = false)) {
                        navController.navigate("home") {
                            launchSingleTop = true
                        }
                    }
                }

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = Color.Transparent,
                    contentWindowInsets = if (isSplashScreen) {
                        WindowInsets(0, 0, 0, 0)
                    } else {
                        ScaffoldDefaults.contentWindowInsets
                    },
                    contentColor = MaterialTheme.colorScheme.onBackground,
                    topBar = {
                        if (currentRoute != "splash") {
                            TopAppBar(
                                title = {
                                    Text(
                                        text = "MyRefriTech",
                                        style = MaterialTheme.typography.titleLarge
                                    )
                                },
                                colors = TopAppBarDefaults.topAppBarColors(
                                    containerColor = Color.Transparent,
                                    scrolledContainerColor = Color.Transparent,
                                    titleContentColor = MaterialTheme.colorScheme.onSurface,
                                    actionIconContentColor = MaterialTheme.colorScheme.primary
                                ),
                                actions = {
                                    IconButton(
                                        onClick = navigateToHome,
                                        modifier = Modifier.semantics {
                                            contentDescription = "Ir para a tela inicial"
                                        }
                                    ) {
                                        Text(
                                            text = "⌂",
                                            fontSize = 28.sp
                                        )
                                    }

                                    IconButton(
                                        onClick = { isNavigationMenuExpanded = true },
                                        modifier = Modifier.semantics {
                                            contentDescription = "Abrir menu de navegação"
                                        }
                                    ) {
                                        Text(
                                            text = "⋮",
                                            fontSize = 28.sp
                                        )
                                    }

                                    DropdownMenu(
                                        expanded = isNavigationMenuExpanded,
                                        onDismissRequest = {
                                            isNavigationMenuExpanded = false
                                        }
                                    ) {
                                        DropdownMenuItem(
                                            text = { Text("Configurações") },
                                            onClick = {
                                                isNavigationMenuExpanded = false
                                                navController.navigate("settings") {
                                                    launchSingleTop = true
                                                }
                                            }
                                        )
                                        DropdownMenuItem(
                                            text = { Text("Sobre o aplicativo") },
                                            onClick = {
                                                isNavigationMenuExpanded = false
                                                navController.navigate("about") {
                                                    launchSingleTop = true
                                                }
                                            }
                                        )
                                    }
                                }
                            )
                        }
                    }
                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = "splash",
                        modifier = if (isSplashScreen) {
                            Modifier.fillMaxSize()
                        } else {
                            Modifier.padding(innerPadding)
                        }
                    ) {

                        composable("splash") {
                            SplashScreen(
                                onFinished = {
                                    navController.navigate("home") {
                                        popUpTo("splash") {
                                            inclusive = true
                                        }
                                    }
                                    showDevelopmentNotice = true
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
                                },
                                onTechnicalLibraryClick = {
                                    showTechnicalLibraryNotice = true
                                },
                                onRefrigerantRulerClick = {
                                    showRefrigerantRulerNotice = true
                                }
                            )
                        }


                        composable("settings") {
                            SettingsScreen(
                                themePreference = appSettings.themePreference,
                                isTextEnlarged = appSettings.isTextEnlarged,
                                onThemePreferenceChange = settingsViewModel::setThemePreference,
                                onTextEnlargedChange = settingsViewModel::setTextEnlarged,
                                onRestoreDefaults = settingsViewModel::restoreDefaults,
                                onBackClick = { navController.popBackStack() }
                            )
                        }

                        composable("about") {
                            AboutScreen(
                                onBackClick = { navController.popBackStack() }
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
                                        navController.navigate(
                                            "diagnosis/${Uri.encode(equipment)}/${Uri.encode(symptom)}"
                                        )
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
                                    shareData = InvestigationShareData(
                                        equipment = module.title,
                                        symptom = module.symptoms.getOrNull(symptomIndex)?.title,
                                        possibleCause = cause.title,
                                        checks = cause.checks
                                    ),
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
                                shareData = InvestigationShareData(
                                    equipment = module.title,
                                    symptom = null,
                                    possibleCause = "Varredura técnica completa",
                                    checks = module.completeScan,
                                    isFullScan = true
                                ),
                                onBackClick = { navController.popBackStack() }
                            )
                        }

                        composable("diagnosis/{equipment}/{symptom}") { backStackEntry ->
                            val equipment = backStackEntry.arguments?.getString("equipment")
                                ?: "Equipamento não informado"
                            val symptom = backStackEntry.arguments?.getString("symptom")
                                ?: "Sintoma não informado"

                            DiagnosisScreen(
                                symptom = symptom,
                                onBackClick = {
                                    navController.popBackStack()
                                },
                                onCauseSelected = { cause ->
                                    navController.navigate(
                                        "investigation/${Uri.encode(equipment)}/${Uri.encode(symptom)}/${Uri.encode(cause)}"
                                    )
                                },
                                onFullScanClick = {
                                    navController.navigate("full_scan")
                                }
                            )
                        }

                        composable("investigation/{equipment}/{symptom}/{cause}") { backStackEntry ->
                            val equipment = backStackEntry.arguments?.getString("equipment")
                                ?: "Equipamento não informado"
                            val symptom = backStackEntry.arguments?.getString("symptom")
                                ?: "Sintoma não informado"
                            val cause = backStackEntry.arguments?.getString("cause")
                                ?: "Causa não informada"

                            InvestigationScreen(
                                equipment = equipment,
                                symptom = symptom,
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

                if (showDevelopmentNotice) {
                    AppNoticeDialog(
                        title = "Versão 1.0",
                        message = "O MyRefriTech está em constante desenvolvimento e receberá atualizações com melhorias de funcionalidades, qualidade, conteúdo técnico e correções de falhas ou inconsistências.",
                        onDismiss = { showDevelopmentNotice = false }
                    )
                }

                if (showTechnicalLibraryNotice) {
                    AppNoticeDialog(
                        title = "Biblioteca técnica em preparação",
                        message = "Em breve, a Biblioteca técnica reunirá manuais e materiais de referência para consulta no aplicativo.",
                        onDismiss = { showTechnicalLibraryNotice = false },
                        containerColor = MaterialTheme.colorScheme.surfaceVariant,
                        contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                if (showRefrigerantRulerNotice) {
                    AppNoticeDialog(
                        title = "Régua de refrigerantes em preparação",
                        message = "A Régua de refrigerantes será implementada em uma futura atualização do MyRefriTech.",
                        onDismiss = { showRefrigerantRulerNotice = false },
                        containerColor = MaterialTheme.colorScheme.surfaceVariant,
                        contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                    )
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
            .verticalScroll(rememberScrollState())
            .padding(24.dp),

        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Selecione o equipamento",
            modifier = Modifier.semantics { heading() },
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
            .verticalScroll(rememberScrollState())
            .padding(24.dp),

        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = title,
            modifier = Modifier.semantics { heading() },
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
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = equipment,
            modifier = Modifier.semantics { heading() },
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
        delay(4500)
        onFinished()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF061525)),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.splash_screen),
            contentDescription = "MyRefriTech - Diagnóstico em refrigeração comercial",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
    }
}
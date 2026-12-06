package com.afonsomarques.myrefritech.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.afonsomarques.myrefritech.R
import com.afonsomarques.myrefritech.ui.theme.BluePrimary
import com.afonsomarques.myrefritech.ui.theme.BluePrimaryDark
import com.afonsomarques.myrefritech.ui.theme.BlueSecondary

private enum class HomeActionIcon {
    DIAGNOSTIC,
    CONTROLLERS,
    LIBRARY,
    REFRIGERANTS
}

@Composable
fun HomeScreen(
    onDiagnosticClick: () -> Unit,
    onControllersClick: () -> Unit,
    onTechnicalLibraryClick: () -> Unit,
    onRefrigerantRulerClick: () -> Unit
) {
    Box(modifier = Modifier.fillMaxSize()) {
        HomeDecorativeBackground(modifier = Modifier.fillMaxSize())

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Spacer(modifier = Modifier.height(4.dp))

            HomeLogo()

            Text(
                text = "Assistente Técnico de Refrigeração Comercial",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.secondary,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(12.dp))

            HomeActionButton(
                text = "Diagnóstico guiado",
                icon = HomeActionIcon.DIAGNOSTIC,
                onClick = onDiagnosticClick
            )
            HomeActionButton(
                text = "Controladores",
                icon = HomeActionIcon.CONTROLLERS,
                onClick = onControllersClick
            )
            HomeActionButton(
                text = "Biblioteca técnica",
                icon = HomeActionIcon.LIBRARY,
                onClick = onTechnicalLibraryClick
            )
            HomeActionButton(
                text = "Régua de refrigerantes",
                icon = HomeActionIcon.REFRIGERANTS,
                onClick = onRefrigerantRulerClick
            )

            Spacer(modifier = Modifier.height(92.dp))
        }
    }
}

@Composable
private fun HomeLogo() {
    val context = LocalContext.current
    val wolfLogoResource = remember(context) {
        context.resources.getIdentifier("wolf_logo", "drawable", context.packageName)
    }
    val logoResource = wolfLogoResource.takeIf { it != 0 } ?: R.mipmap.ic_launcher_foreground

    Image(
        painter = painterResource(id = logoResource),
        contentDescription = "Logotipo MyRefriTech",
        modifier = Modifier
            .fillMaxWidth(0.72f)
            .heightIn(min = 160.dp, max = 250.dp),
        contentScale = ContentScale.Fit
    )
}

@Composable
private fun HomeActionButton(
    text: String,
    icon: HomeActionIcon,
    onClick: () -> Unit
) {
    val shape = RoundedCornerShape(12.dp)
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 56.dp),
        shape = shape,
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Transparent,
            contentColor = Color.White
        ),
        border = ButtonDefaults.outlinedButtonBorder(enabled = true).copy(
            brush = Brush.linearGradient(
                listOf(BluePrimaryDark.copy(alpha = 0.7f), BlueSecondary.copy(alpha = 0.55f))
            )
        ),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = 4.dp,
            pressedElevation = 1.dp
        ),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(0.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .clip(shape)
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(BluePrimary, BlueSecondary, BluePrimary)
                    )
                )
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (icon == HomeActionIcon.CONTROLLERS) {
                HomeControllerDisplayIcon(
                    modifier = Modifier
                        .width(30.dp)
                        .height(30.dp)
                        .clearAndSetSemantics { }
                )
            } else {
                HomeActionCanvasIcon(
                    icon = icon,
                    modifier = Modifier
                        .width(30.dp)
                        .height(30.dp)
                        .clearAndSetSemantics { }
                )
            }
            Spacer(modifier = Modifier.width(14.dp))
            Box(
                modifier = Modifier
                    .width(1.dp)
                    .height(28.dp)
                    .background(BluePrimaryDark.copy(alpha = 0.6f))
            )
            Spacer(modifier = Modifier.width(14.dp))
            Text(
                text = text,
                modifier = Modifier.weight(1f),
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.SemiBold,
                textAlign = TextAlign.Start,
                color = Color.White
            )
        }
    }
}

@Composable
private fun HomeControllerDisplayIcon(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val strokeWidth = 1.8.dp.toPx()
            drawRoundRect(
                color = Color.White.copy(alpha = 0.9f),
                topLeft = Offset(size.width * 0.06f, size.height * 0.2f),
                size = androidx.compose.ui.geometry.Size(size.width * 0.88f, size.height * 0.6f),
                cornerRadius = androidx.compose.ui.geometry.CornerRadius(4.dp.toPx()),
                style = Stroke(width = strokeWidth)
            )
            listOf(0.2f, 0.5f, 0.8f).forEach { position ->
                drawLine(
                    color = Color.White.copy(alpha = 0.9f),
                    start = Offset(size.width * position, 0f),
                    end = Offset(size.width * position, size.height * 0.14f),
                    strokeWidth = strokeWidth,
                    cap = StrokeCap.Round
                )
                drawLine(
                    color = Color.White.copy(alpha = 0.9f),
                    start = Offset(size.width * position, size.height * 0.86f),
                    end = Offset(size.width * position, size.height),
                    strokeWidth = strokeWidth,
                    cap = StrokeCap.Round
                )
            }
        }
        Text(
            text = "1,0",
            color = BluePrimaryDark,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun HomeActionCanvasIcon(
    icon: HomeActionIcon,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val color = Color.White
        val stroke = Stroke(width = 2.2.dp.toPx(), cap = StrokeCap.Round)
        val center = Offset(size.width / 2f, size.height / 2f)

        when (icon) {
            HomeActionIcon.DIAGNOSTIC -> {
                drawCircle(color = color, radius = size.minDimension * 0.28f, center = center, style = stroke)
                drawLine(
                    color = color,
                    start = Offset(size.width * 0.67f, size.height * 0.67f),
                    end = Offset(size.width * 0.9f, size.height * 0.9f),
                    strokeWidth = stroke.width,
                    cap = StrokeCap.Round
                )
                drawLine(color, Offset(size.width * 0.28f, center.y), Offset(size.width * 0.52f, center.y), stroke.width, StrokeCap.Round)
                drawLine(color, Offset(size.width * 0.4f, size.height * 0.38f), Offset(size.width * 0.4f, size.height * 0.62f), stroke.width, StrokeCap.Round)
            }

            HomeActionIcon.CONTROLLERS -> {
                drawRoundRect(
                    color = color,
                    topLeft = Offset(size.width * 0.25f, size.height * 0.25f),
                    size = androidx.compose.ui.geometry.Size(size.width * 0.5f, size.height * 0.5f),
                    cornerRadius = androidx.compose.ui.geometry.CornerRadius(3.dp.toPx()),
                    style = stroke
                )
                listOf(0.32f, 0.5f, 0.68f).forEach { position ->
                    drawLine(color, Offset(size.width * position, 0f), Offset(size.width * position, size.height * 0.18f), stroke.width, StrokeCap.Round)
                    drawLine(color, Offset(size.width * position, size.height * 0.82f), Offset(size.width * position, size.height), stroke.width, StrokeCap.Round)
                }
                drawCircle(color, size.minDimension * 0.06f, center)
            }

            HomeActionIcon.LIBRARY -> {
                repeat(3) { index ->
                    val top = size.height * (0.18f + index * 0.23f)
                    drawRoundRect(
                        color = color,
                        topLeft = Offset(size.width * 0.18f, top),
                        size = androidx.compose.ui.geometry.Size(size.width * 0.64f, size.height * 0.15f),
                        cornerRadius = androidx.compose.ui.geometry.CornerRadius(2.dp.toPx()),
                        style = stroke
                    )
                }
            }

            HomeActionIcon.REFRIGERANTS -> {
                drawRoundRect(
                    color = color,
                    topLeft = Offset(size.width * 0.3f, size.height * 0.2f),
                    size = androidx.compose.ui.geometry.Size(size.width * 0.4f, size.height * 0.65f),
                    cornerRadius = androidx.compose.ui.geometry.CornerRadius(5.dp.toPx()),
                    style = stroke
                )
                drawLine(color, Offset(size.width * 0.4f, size.height * 0.12f), Offset(size.width * 0.6f, size.height * 0.12f), stroke.width, StrokeCap.Round)
                drawLine(color, Offset(center.x, size.height * 0.37f), Offset(center.x, size.height * 0.67f), stroke.width, StrokeCap.Round)
                drawLine(color, Offset(size.width * 0.37f, center.y), Offset(size.width * 0.63f, center.y), stroke.width, StrokeCap.Round)
            }
        }
    }
}

@Composable
private fun HomeDecorativeBackground(modifier: Modifier = Modifier) {
    val colors = MaterialTheme.colorScheme
    Canvas(modifier = modifier) {
        val firstWaveTop = size.height * 0.79f
        val firstWave = Path().apply {
            moveTo(0f, firstWaveTop)
            cubicTo(
                size.width * 0.22f, firstWaveTop - size.height * 0.05f,
                size.width * 0.47f, firstWaveTop + size.height * 0.06f,
                size.width, firstWaveTop - size.height * 0.08f
            )
            lineTo(size.width, size.height)
            lineTo(0f, size.height)
            close()
        }
        drawPath(
            path = firstWave,
            color = colors.primaryContainer.copy(alpha = 0.45f)
        )

        val secondWave = Path().apply {
            moveTo(0f, size.height * 0.88f)
            cubicTo(
                size.width * 0.28f, size.height * 0.95f,
                size.width * 0.65f, size.height * 0.77f,
                size.width, size.height * 0.82f
            )
            lineTo(size.width, size.height)
            lineTo(0f, size.height)
            close()
        }
        drawPath(
            path = secondWave,
            color = colors.tertiary.copy(alpha = 0.16f)
        )


    }
}

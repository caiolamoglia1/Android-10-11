package com.studytrack.app.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.Book
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.studytrack.app.R
import com.studytrack.app.data.StudySessionRepository
import java.time.LocalDate
import java.time.format.TextStyle
import java.util.Locale

/**
 * Tela de estatísticas e progresso
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StatisticsScreen(
    onNavigateToHome: () -> Unit
) {
    var selectedTab by remember { mutableStateOf(1) }
    
    val totalMinutes = StudySessionRepository.getTotalMinutes()
    val minutesBySubject = StudySessionRepository.getMinutesBySubject()
    val sessionCountBySubject = StudySessionRepository.getSessionCountBySubject()

    val hours = totalMinutes / 60
    val minutes = totalMinutes % 60

    val currentMonth = LocalDate.now().month.getDisplayName(TextStyle.FULL, Locale("pt", "BR"))
    val currentYear = LocalDate.now().year

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.statistics),
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surfaceContainer
            ) {
                NavigationBarItem(
                    icon = {
                        Icon(
                            if (selectedTab == 0) Icons.Filled.Book else Icons.Outlined.Book,
                            contentDescription = stringResource(R.string.sessions)
                        )
                    },
                    label = { Text(stringResource(R.string.sessions)) },
                    selected = selectedTab == 0,
                    onClick = {
                        selectedTab = 0
                        onNavigateToHome()
                    }
                )
                NavigationBarItem(
                    icon = {
                        Icon(
                            if (selectedTab == 1) Icons.Filled.BarChart else Icons.Outlined.BarChart,
                            contentDescription = stringResource(R.string.statistics)
                        )
                    },
                    label = { Text(stringResource(R.string.statistics)) },
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 }
                )
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Card de Total
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = "📈 ",
                                style = MaterialTheme.typography.headlineMedium
                            )
                            Text(
                                text = "Total em $currentMonth $currentYear",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = "${hours}h ${minutes}min",
                            style = MaterialTheme.typography.displaySmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }

            // Card de Tempo por Disciplina
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.time_by_subject),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        if (minutesBySubject.isNotEmpty()) {
                            SubjectTimeChart(minutesBySubject = minutesBySubject)
                        } else {
                            Text(
                                text = "Nenhum dado disponível",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            // Título Detalhamento
            item {
                Text(
                    text = stringResource(R.string.subject_breakdown),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }

            // Cards de Resumo por Disciplina
            items(minutesBySubject.toList()) { (subject, totalMinutes) ->
                val sessionCount = sessionCountBySubject[subject] ?: 0
                val subjectHours = totalMinutes / 60
                val subjectMinutes = totalMinutes % 60

                OutlinedCard(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.outlinedCardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = "📚 $subject",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "$sessionCount ${if (sessionCount == 1) "sessão" else "sessões"} • ${subjectHours}h ${subjectMinutes}min total",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SubjectTimeChart(minutesBySubject: Map<String, Int>) {
    val maxMinutes = minutesBySubject.values.maxOrNull() ?: 1
    val primaryColor = MaterialTheme.colorScheme.primary
    val surfaceVariant = MaterialTheme.colorScheme.surfaceVariant

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        minutesBySubject.forEach { (subject, minutes) ->
            SubjectBar(
                subject = subject,
                minutes = minutes,
                maxMinutes = maxMinutes,
                primaryColor = primaryColor,
                surfaceVariant = surfaceVariant
            )
        }
    }
}

@Composable
private fun SubjectBar(
    subject: String,
    minutes: Int,
    maxMinutes: Int,
    primaryColor: Color,
    surfaceVariant: Color
) {
    val hours = minutes / 60
    val mins = minutes % 60
    val percentage = (minutes.toFloat() / maxMinutes.toFloat()).coerceIn(0f, 1f)

    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = subject,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.weight(1f),
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = "${hours}h ${mins}min",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Spacer(modifier = Modifier.height(4.dp))

        // Barra de progresso customizada
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(16.dp)
        ) {
            val canvasWidth = size.width
            val canvasHeight = size.height

            // Barra de fundo
            drawRoundRect(
                color = surfaceVariant,
                topLeft = Offset(0f, 0f),
                size = Size(canvasWidth, canvasHeight),
                cornerRadius = CornerRadius(8.dp.toPx(), 8.dp.toPx())
            )

            // Barra de progresso
            if (percentage > 0f) {
                drawRoundRect(
                    color = primaryColor,
                    topLeft = Offset(0f, 0f),
                    size = Size(canvasWidth * percentage, canvasHeight),
                    cornerRadius = CornerRadius(8.dp.toPx(), 8.dp.toPx())
                )
            }
        }
    }
}

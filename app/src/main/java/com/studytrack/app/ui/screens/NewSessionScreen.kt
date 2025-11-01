package com.studytrack.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.studytrack.app.R
import com.studytrack.app.data.StudySession
import com.studytrack.app.data.StudySessionRepository
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter

/**
 * Tela de cadastro de nova sessão de estudo
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NewSessionScreen(
    onNavigateBack: () -> Unit
) {
    var subject by remember { mutableStateOf("") }
    var date by remember { mutableStateOf(LocalDate.now()) }
    var time by remember { mutableStateOf(LocalTime.now()) }
    var duration by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }

    var showDatePicker by remember { mutableStateOf(false) }
    var showTimePicker by remember { mutableStateOf(false) }

    var subjectError by remember { mutableStateOf(false) }
    var durationError by remember { mutableStateOf(false) }

    val dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy")
    val timeFormatter = DateTimeFormatter.ofPattern("HH:mm")

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.new_session),
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Voltar"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Campo Disciplina
            OutlinedTextField(
                value = subject,
                onValueChange = {
                    subject = it
                    subjectError = false
                },
                label = {
                    Text("${stringResource(R.string.subject)} ${stringResource(R.string.required)}")
                },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                isError = subjectError,
                supportingText = if (subjectError) {
                    { Text("Campo obrigatório") }
                } else null,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outline
                )
            )

            // Campo Data
            OutlinedTextField(
                value = date.format(dateFormatter),
                onValueChange = { },
                label = {
                    Text("${stringResource(R.string.date)} ${stringResource(R.string.required)}")
                },
                modifier = Modifier.fillMaxWidth(),
                readOnly = true,
                trailingIcon = {
                    IconButton(onClick = { showDatePicker = true }) {
                        Icon(Icons.Default.CalendarToday, contentDescription = "Selecionar data")
                    }
                },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outline
                )
            )

            // Campo Horário
            OutlinedTextField(
                value = time.format(timeFormatter),
                onValueChange = { },
                label = {
                    Text("${stringResource(R.string.time)} ${stringResource(R.string.required)}")
                },
                modifier = Modifier.fillMaxWidth(),
                readOnly = true,
                trailingIcon = {
                    IconButton(onClick = { showTimePicker = true }) {
                        Icon(Icons.Default.Schedule, contentDescription = "Selecionar horário")
                    }
                },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outline
                )
            )

            // Campo Duração
            OutlinedTextField(
                value = duration,
                onValueChange = {
                    if (it.isEmpty() || it.all { char -> char.isDigit() }) {
                        duration = it
                        durationError = false
                    }
                },
                label = {
                    Text("${stringResource(R.string.duration_minutes)} ${stringResource(R.string.required)}")
                },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true,
                isError = durationError,
                supportingText = if (durationError) {
                    { Text("Digite um valor válido") }
                } else null,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outline
                )
            )

            // Campo Anotações
            OutlinedTextField(
                value = notes,
                onValueChange = { notes = it },
                label = { Text(stringResource(R.string.notes)) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp),
                minLines = 3,
                maxLines = 5,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outline
                )
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Botão Salvar
            Button(
                onClick = {
                    var hasError = false

                    if (subject.isBlank()) {
                        subjectError = true
                        hasError = true
                    }

                    if (duration.isBlank() || duration.toIntOrNull() == null || duration.toInt() <= 0) {
                        durationError = true
                        hasError = true
                    }

                    if (!hasError) {
                        // Criar nova sessão
                        val newSession = StudySession(
                            subject = subject.trim(),
                            date = date,
                            time = time,
                            durationMinutes = duration.toInt(),
                            notes = notes.trim()
                        )

                        StudySessionRepository.addSession(newSession)
                        onNavigateBack()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            ) {
                Text(
                    text = stringResource(R.string.save_session),
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    }

    // DatePicker Dialog (simplificado - em produção use DatePickerDialog do Material 3)
    if (showDatePicker) {
        AlertDialog(
            onDismissRequest = { showDatePicker = false },
            title = { Text("Data da Sessão") },
            text = {
                Text("Data selecionada: ${date.format(dateFormatter)}\n\nEm produção, use o DatePicker do Material 3.")
            },
            confirmButton = {
                TextButton(onClick = { showDatePicker = false }) {
                    Text("OK")
                }
            }
        )
    }

    // TimePicker Dialog (simplificado - em produção use TimePickerDialog do Material 3)
    if (showTimePicker) {
        AlertDialog(
            onDismissRequest = { showTimePicker = false },
            title = { Text("Horário da Sessão") },
            text = {
                Text("Horário selecionado: ${time.format(timeFormatter)}\n\nEm produção, use o TimePicker do Material 3.")
            },
            confirmButton = {
                TextButton(onClick = { showTimePicker = false }) {
                    Text("OK")
                }
            }
        )
    }
}

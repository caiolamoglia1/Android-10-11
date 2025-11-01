package com.studytrack.app.data

import androidx.compose.runtime.mutableStateListOf
import java.time.LocalDate
import java.time.LocalTime

/**
 * Repositório simples para gerenciar sessões de estudo (sem Room)
 * Na Etapa 2, isso será substituído por Room + ViewModel + Hilt
 */
object StudySessionRepository {
    private val _sessions = mutableStateListOf<StudySession>()
    val sessions: List<StudySession> get() = _sessions.sortedByDescending { it.date.atTime(it.time) }

    init {
        // Dados de exemplo
        addSession(
            StudySession(
                subject = "Programação Android",
                date = LocalDate.of(2025, 10, 28),
                time = LocalTime.of(19, 0),
                durationMinutes = 135,
                notes = "Estudei Jetpack Compose e Material Design 3"
            )
        )
        addSession(
            StudySession(
                subject = "Cálculo II",
                date = LocalDate.of(2025, 10, 29),
                time = LocalTime.of(14, 30),
                durationMinutes = 90,
                notes = "Revisei derivadas e integrais"
            )
        )
        addSession(
            StudySession(
                subject = "Química Orgânica",
                date = LocalDate.of(2025, 10, 28),
                time = LocalTime.of(10, 0),
                durationMinutes = 45,
                notes = ""
            )
        )
        addSession(
            StudySession(
                subject = "Programação Android",
                date = LocalDate.of(2025, 10, 27),
                time = LocalTime.of(20, 0),
                durationMinutes = 120,
                notes = "Navigation Compose e arquitetura MVVM"
            )
        )
        addSession(
            StudySession(
                subject = "Física II",
                date = LocalDate.of(2025, 10, 26),
                time = LocalTime.of(15, 0),
                durationMinutes = 60,
                notes = "Eletromagnetismo"
            )
        )
    }

    fun addSession(session: StudySession) {
        _sessions.add(session)
    }

    fun getTotalMinutes(): Int {
        return _sessions.sumOf { it.durationMinutes }
    }

    fun getMinutesBySubject(): Map<String, Int> {
        return _sessions.groupBy { it.subject }
            .mapValues { entry -> entry.value.sumOf { it.durationMinutes } }
            .toList()
            .sortedByDescending { it.second }
            .toMap()
    }

    fun getSessionCountBySubject(): Map<String, Int> {
        return _sessions.groupBy { it.subject }
            .mapValues { it.value.size }
    }
}

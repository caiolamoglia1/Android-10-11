package com.studytrack.app.data

import java.time.LocalDate
import java.time.LocalTime

/**
 * Representa uma sessão de estudo
 */
data class StudySession(
    val id: String = java.util.UUID.randomUUID().toString(),
    val subject: String,
    val date: LocalDate,
    val time: LocalTime,
    val durationMinutes: Int,
    val notes: String = ""
)

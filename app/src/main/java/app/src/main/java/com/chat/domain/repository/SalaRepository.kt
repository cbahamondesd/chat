package app.src.main.java.com.chat.domain.repository

import app.src.main.java.com.chat.domain.model.Sala

interface SalaRepository {
    suspend fun obtenerSalas(): List<Sala>
}
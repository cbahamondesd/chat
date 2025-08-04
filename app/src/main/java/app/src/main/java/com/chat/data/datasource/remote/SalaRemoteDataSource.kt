package app.src.main.java.com.chat.data.datasource.remote

import com.sakhura.chatapp.domain.model.Sala

interface SalaRemoteDataSource {
    suspend fun obtenerSalas(): List<Sala>
}
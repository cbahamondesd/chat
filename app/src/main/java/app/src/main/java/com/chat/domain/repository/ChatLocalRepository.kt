package app.src.main.java.com.chat.domain.repository

import app.src.main.java.com.chat.domain.model.EstadoMensaje
import app.src.main.java.com.chat.domain.model.Mensaje

interface ChatLocalRepository {
    suspend fun obtenerMensajes(salaId: String): List<Mensaje>
    suspend fun guardarMensaje(mensaje: Mensaje, salaId: String)

    override suspend fun actualizarEstado(timestamp: Long, estado: EstadoMensaje) {
        dao.actualizarEstadoMensaje(timestamp, estado.name)
    }

}
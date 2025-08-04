package app.src.main.java.com.chat.domain.repository

import app.src.main.java.com.chat.data.database.entity.MensajeEntity
import app.src.main.java.com.chat.data.database.dao.MensajeDao
import app.src.main.java.com.chat.domain.model.Mensaje
import app.src.main.java.com.chat.domain.repository.ChatLocalRepository
import javax.inject.Inject

class ChatLocalRepositoryImpl @Inject constructor(
    private val dao: MensajeDao
) : ChatLocalRepository {

    override suspend fun obtenerMensajes(salaId: String): List<Mensaje> {
        return dao.getMensajesPorSala(salaId).map {
            Mensaje(it.contenido, it.remitente, it.timestamp)
        }
    }

    override suspend fun guardarMensaje(mensaje: Mensaje, salaId: String) {
        dao.insertarMensaje(
            MensajeEntity(
                contenido = mensaje.contenido,
                remitente = mensaje.remitente,
                timestamp = mensaje.timestamp,
                salaId = salaId
            )
        )
    }
}
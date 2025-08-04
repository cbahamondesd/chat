package app.src.main.java.com.chat.domain.usecase

import app.src.main.java.com.chat.domain.repository.ChatRepository
import javax.inject.Inject

class EnviarMensajeUseCase @Inject constructor(
    private val repo: ChatRepository
) {
    fun enviar(mensaje: String) = repo.enviar(mensaje)
}
package app.src.main.java.com.chat.domain.usecase

import app.src.main.java.com.chat.domain.repository.ChatRepository

class ConectarChatUseCase @Inject constructor(
    private val repo: ChatRepository
) {
    fun conectar(salaId: String, onMensaje: (String) -> Unit) {
        repo.conectar(salaId, onMensaje)
    }
}
package app.src.main.java.com.chat.domain.repository

interface ChatRepository {
    fun conectar(salaId: String, onMensaje: (String) -> Unit)
    fun enviar(mensaje: String)
    fun cerrar()
}
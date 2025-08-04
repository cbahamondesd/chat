package app.src.main.java.com.chat.domain.repository

interface AuthRepository {
    suspend fun login(email: String, password: String): Boolean
}
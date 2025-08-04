package app.src.main.java.com.chat.data.datasource.remote

interface AuthRemoteDataSource {
    suspend fun login(email: String, password: String): Boolean
}
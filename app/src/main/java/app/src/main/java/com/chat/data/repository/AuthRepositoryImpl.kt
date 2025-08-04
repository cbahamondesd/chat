package app.src.main.java.com.chat.data.repository

import app.src.main.java.com.chat.data.datasource.remote.AuthRemoteDataSource
import app.src.main.java.com.chat.data.repository.AuthRepository
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val remote: AuthRemoteDataSource
) : AuthRepository {
    override suspend fun login(email: String, password: String): Boolean {
        return remote.login(email, password)
    }
}
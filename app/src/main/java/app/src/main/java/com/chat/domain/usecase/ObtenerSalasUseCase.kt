package app.src.main.java.com.chat.domain.usecase

import app.src.main.java.com.chat.domain.model.Sala
import app.src.main.java.com.chat.domain.repository.SalaRepository
import javax.inject.Inject

class ObtenerSalasUseCase @Inject constructor(
    private val repository: SalaRepository
) {
    suspend operator fun invoke(): List<Sala> = repository.obtenerSalas()
}
package app.src.main.java.com.chat.data.database

import androidx.room.Entity

@Entity
data class Mensaje(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val contenido: String,
    val estado: String // "enviado", "entregado", "leído"
)
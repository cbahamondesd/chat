package app.src.main.java.com.chat.data.database


import androidx.room.Database
import androidx.room.RoomDatabase
import app.src.main.java.com.chat.data.database.dao.MensajeDao
import app.src.main.java.com.chat.data.database.entity.MensajeEntity

@Database(entities = [MensajeEntity::class], version = 1)
abstract class ChatDatabase : RoomDatabase() {
    abstract fun mensajeDao(): MensajeDao
}
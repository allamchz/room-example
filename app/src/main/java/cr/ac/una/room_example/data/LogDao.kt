package cr.ac.una.room_example.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface LogDao {
    @Insert
    suspend fun insert(log: Log)

    @Query("SELECT * FROM logs ORDER BY timestamp DESC")
    fun getAll(): Flow<List<Log>>
}

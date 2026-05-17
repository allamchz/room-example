package cr.ac.una.room_example

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import cr.ac.una.room_example.data.AppDatabase
import cr.ac.una.room_example.data.Log
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class LogViewModel(app: Application) : AndroidViewModel(app) {
    private val dao = AppDatabase.getInstance(app).logDao()

    val logs = dao.getAll().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = emptyList()
    )

    fun addLog() {
        viewModelScope.launch {
            dao.insert(Log(message = "Registro #${System.currentTimeMillis()}"))
        }
    }
}

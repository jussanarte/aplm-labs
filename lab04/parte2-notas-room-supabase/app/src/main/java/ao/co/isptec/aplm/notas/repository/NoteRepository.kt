package ao.co.isptec.aplm.notas.repository

import android.util.Log
import androidx.room.withTransaction
import kotlinx.coroutines.flow.Flow
import ao.co.isptec.aplm.notas.NoteDatabase
import ao.co.isptec.aplm.notas.model.Note

class NoteRepository(private val db: NoteDatabase) {
    private val dao = db.noteDao()
    private val remote = SupabaseNoteRepository()

    // 1) A UI lê SEMPRE da base de dados local (cache)
    val allNotes: Flow<List<Note>> = dao.getAllNotes()

    // 2) Vai buscar as notas mais recentes ao Supabase e actualiza a cache
    suspend fun refresh() {
        try {
            val remoteNotes = remote.fetchNotes()
            db.withTransaction {
                dao.clearAll()
                dao.insertAll(remoteNotes)
            }
        } catch (e: Exception) {
            Log.e("NoteRepository", "Sem ligação ao Supabase; a usar a cache local", e)
        }
    }

    suspend fun insert(note: Note) {
        try {
            remote.insert(note)
            refresh()
        } catch (e: Exception) {
            Log.e("NoteRepository", "Falha ao enviar a nota", e)
        }
    }

    suspend fun delete(note: Note) {
        try {
            remote.delete(note)
            refresh()
        } catch (e: Exception) {
            Log.e("NoteRepository", "Falha ao apagar a nota", e)
        }
    }
}
package ao.co.isptec.aplm.notas.repository

import io.github.jan.supabase.postgrest.postgrest
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import ao.co.isptec.aplm.notas.supabase
import ao.co.isptec.aplm.notas.model.Note

class SupabaseNoteRepository {
    private val notesTable = supabase.postgrest["notes"]

    suspend fun fetchNotes(): List<Note> = notesTable.select().decodeList<Note>()

    fun getAllNotes(): Flow<List<Note>> = flow { emit(fetchNotes()) }

    suspend fun insert(note: Note) { notesTable.insert(note) }

    suspend fun delete(note: Note) {
        notesTable.delete {
            filter { eq("id", note.id) }
        }
    }
}
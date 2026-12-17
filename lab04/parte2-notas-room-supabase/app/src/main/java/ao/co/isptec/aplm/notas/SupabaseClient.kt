package ao.co.isptec.aplm.notas

import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest

val supabase = createSupabaseClient(
    supabaseUrl = "COLA_AQUI_O_URL",
    supabaseKey = "COLA_AQUI_A_CHAVE"


) {
    install(Postgrest)
}
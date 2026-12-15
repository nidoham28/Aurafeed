package core.service

import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.functions.Functions
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.realtime.Realtime
import io.github.jan.supabase.storage.Storage

class SupabaseService(
    private val url: String = SupabaseConfig.url,
    private val publishableKey: String = SupabaseConfig.publishableKey,
) {
    val client: SupabaseClient by lazy {
        require(url.isNotBlank()) { "Set SupabaseConfig.url before making Supabase requests." }
        require(publishableKey.isNotBlank()) {
            "Set SupabaseConfig.publishableKey before making Supabase requests."
        }

        createSupabaseClient(url.trim(), publishableKey.trim()) {
            install(Auth)
            install(Postgrest)
            install(Realtime)
            install(Storage)
            install(Functions)
        }
    }
}

object SupabaseConfig {
    const val url = ""
    const val publishableKey = ""
}

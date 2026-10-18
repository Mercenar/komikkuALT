package eu.kanade.tachiyomi.data.track.mangaupdates.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class MUUserList(
    @SerialName("list_id")
    val listId: Long,
    val title: String = "",
    /**
     * One of "read", "wish", "complete", "unfinished" or "hold".
     */
    val type: String? = null,
    val custom: Boolean = false,
)

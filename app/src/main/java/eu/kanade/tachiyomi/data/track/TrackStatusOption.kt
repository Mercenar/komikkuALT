package eu.kanade.tachiyomi.data.track

import dev.icerock.moko.resources.StringResource

/**
 * A status that can be selected for a track.
 *
 * Built-in statuses use [label], while user-defined statuses (for example MangaUpdates
 * custom lists) carry a server-provided [customLabel] that isn't translated.
 */
data class TrackStatusOption(
    val id: Long,
    val label: StringResource? = null,
    val customLabel: String? = null,
)

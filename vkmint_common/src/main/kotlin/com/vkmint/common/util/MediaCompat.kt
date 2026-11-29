package com.vkmint.common.util

import android.media.MediaMetadataRetriever

/**
 * Releases [MediaMetadataRetriever] on both normal completion and exception paths.
 *
 * `MediaMetadataRetriever` only implements `AutoCloseable` starting on API 29, while the apps'
 * `minSdk` is 26, so stdlib `use {}` cannot be called safely across all supported API levels.
 */
inline fun <R> MediaMetadataRetriever.useCompat(block: (MediaMetadataRetriever) -> R): R {
    return try {
        block(this)
    } finally {
        try {
            release()
        } catch (_: Throwable) {
        }
    }
}

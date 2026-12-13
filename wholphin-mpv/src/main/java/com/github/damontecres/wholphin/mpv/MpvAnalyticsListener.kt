package com.github.damontecres.wholphin.mpv

import androidx.media3.common.C

/**
 * Listen for basic libmpv analytic such as bitrate
 */
interface MpvAnalyticsListener {
    /**
     * Called when the bitrate changes
     *
     * @param bitrate the latest bitrate
     * @param type the type of track (video, audio, or text)
     */
    fun onBitrateChange(
        bitrate: Long,
        type: @C.TrackType Int,
    )

    /**
     * Called when the dropped frame count changes
     */
    fun onDroppedFrames(frames: Long)
}

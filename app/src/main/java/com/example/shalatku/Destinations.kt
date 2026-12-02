package com.example.shalatku

import kotlinx.serialization.Serializable

// Start destination untuk NavHost kecil di dalam tab Tracker.
// Bukan tab Home di bottom bar.
@Serializable
object Home

@Serializable
data class PrayerDetail(val name: String)

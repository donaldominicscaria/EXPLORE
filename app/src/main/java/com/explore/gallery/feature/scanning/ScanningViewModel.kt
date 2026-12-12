package com.explore.gallery.feature.scanning

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * Scanning screen ViewModel (mock for Phase 1). Simulates scanning progress.
 */
class ScanningViewModel : ViewModel() {

    var progress: Float = 0f
        private set

    var status: String = "Initializing scan…"
        private set

    fun startScan(onProgress: (Float, String) -> Unit, onComplete: () -> Unit) {
        viewModelScope.launch {
            val stages = listOf(
                Pair("Indexing photos…", 20f),
                Pair("Detecting faces…", 50f),
                Pair("Grouping by person…", 80f),
                Pair("Finalizing…", 100f),
            )
            for ((label, pct) in stages) {
                status = label
                progress = pct
                onProgress(pct, label)
                delay(800)
            }
            onComplete()
        }
    }
}

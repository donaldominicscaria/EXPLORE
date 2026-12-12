package com.explore.gallery.feature.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * Splash screen ViewModel. After a short brand-reveal delay it signals the
 * navigation shell to move to the gallery (Phase 1 mock flow).
 */
class SplashViewModel : ViewModel() {

    fun initialize(onFinished: () -> Unit) {
        viewModelScope.launch {
            // Simulate on-device face indexing warm-up.
            delay(1500)
            onFinished()
        }
    }
}

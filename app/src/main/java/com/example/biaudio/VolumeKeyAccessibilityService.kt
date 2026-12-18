package com.example.biaudio

import android.accessibilityservice.AccessibilityService
import android.content.Intent
import android.view.KeyEvent
import android.view.accessibility.AccessibilityEvent

class VolumeKeyAccessibilityService : AccessibilityService() {
    private val handledKeys = mutableSetOf<Int>()

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {}
    override fun onInterrupt() {}

    override fun onKeyEvent(event: KeyEvent): Boolean {
        val key = event.keyCode
        if (key != KeyEvent.KEYCODE_VOLUME_UP && key != KeyEvent.KEYCODE_VOLUME_DOWN) return super.onKeyEvent(event)

        if (event.action == KeyEvent.ACTION_DOWN && event.repeatCount == 0) {
            handledKeys.add(key)
            val action = if (key == KeyEvent.KEYCODE_VOLUME_UP) AudioService.ACTION_REPEAT else AudioService.ACTION_NEXT
            // The playback service is started by the app before locking the screen.
            startService(Intent(this, AudioService::class.java).setAction(action))
            return true
        }
        if (event.action == KeyEvent.ACTION_UP && handledKeys.remove(key)) return true
        return handledKeys.contains(key)
    }
}

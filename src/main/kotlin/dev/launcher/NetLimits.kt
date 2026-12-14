package dev.launcher

import kotlinx.coroutines.delay
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

/**
 * A coroutine-friendly concurrency gate whose limit is read live from
 * [SettingsStore] on every acquire, so slider changes apply instantly
 * without restarting the app or any workers.
 */
class DynamicGate(private val limit: () -> Int) {
    private val mutex = Mutex()
    private var active = 0

    suspend fun <T> withPermit(block: suspend () -> T): T {
        mutex.withLock {
            while (active >= limit().coerceAtLeast(1)) {
                mutex.unlock()
                delay(25)
                mutex.lock()
            }
            active++
        }
        try {
            return block()
        } finally {
            mutex.withLock { active-- }
        }
    }
}

object NetLimits {
    val downloads = DynamicGate { SettingsStore.load().maxDownloads }
    val writes = DynamicGate { SettingsStore.load().maxWrites }
}

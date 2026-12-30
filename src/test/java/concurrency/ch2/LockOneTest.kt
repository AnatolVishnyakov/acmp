package concurrency.ch2

import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicBoolean
import java.util.concurrent.atomic.AtomicInteger
import kotlin.concurrent.thread

class LockOneTest {
    @Test
    fun secondThreadWaitsUntilFirstUnlocks() {
        val lock = LockOne()
        val firstEntered = CountDownLatch(1)
        val releaseFirst = CountDownLatch(1)
        val secondStarted = CountDownLatch(1)
        val secondEntered = CountDownLatch(1)
        val inside = AtomicInteger(0)
        val overlap = AtomicBoolean(false)

        val first = thread(isDaemon = true, name = "0") {
            lock.lock()
            try {
                if (inside.incrementAndGet() > 1) overlap.set(true)
                firstEntered.countDown()
                releaseFirst.await()
                inside.decrementAndGet()
            } finally {
                lock.unlock()
            }
        }
        val second = thread(isDaemon = true, name = "1") {
            secondStarted.countDown()
            lock.lock()
            try {
                if (inside.incrementAndGet() > 1) overlap.set(true)
                secondEntered.countDown()
                inside.decrementAndGet()
            } finally {
                lock.unlock()
            }
        }

        try {
            assertTrue(firstEntered.await(2, TimeUnit.SECONDS))
            assertTrue(secondStarted.await(2, TimeUnit.SECONDS))
            assertFalse(secondEntered.await(200, TimeUnit.MILLISECONDS))
        } finally {
            releaseFirst.countDown()
            first.join(2_000)
            second.join(2_000)
        }

        assertTrue(secondEntered.await(2, TimeUnit.SECONDS))
        assertFalse(overlap.get())
        assertFalse(first.isAlive)
        assertFalse(second.isAlive)
    }

    @Test
    fun deadlocksWhenBothThreadsRaiseFlags() {
        // Эмулируем оба потока, успевшие выставить flag[i] = true до проверки flag[j].
        val flags = flagArray()
        flags[0].set(true)
        flags[1].set(true)

        val firstStarted = CountDownLatch(1)
        val secondStarted = CountDownLatch(1)
        val firstFinished = CountDownLatch(1)
        val secondFinished = CountDownLatch(1)

        val first = thread(isDaemon = true, name = "0") {
            firstStarted.countDown()
            LockOne().lock()
            firstFinished.countDown()
        }
        val second = thread(isDaemon = true, name = "1") {
            secondStarted.countDown()
            LockOne().lock()
            secondFinished.countDown()
        }

        try {
            assertTrue(firstStarted.await(2, TimeUnit.SECONDS))
            assertTrue(secondStarted.await(2, TimeUnit.SECONDS))
            assertFalse(firstFinished.await(200, TimeUnit.MILLISECONDS))
            assertFalse(secondFinished.await(200, TimeUnit.MILLISECONDS))
        } finally {
            flags[0].set(false)
            flags[1].set(false)
            first.join(2_000)
            second.join(2_000)
        }
    }

    @Suppress("UNCHECKED_CAST")
    private fun flagArray(): Array<AtomicBoolean> {
        val field = LockOne::class.java.getDeclaredField("flag")
        field.isAccessible = true
        return field.get(null) as Array<AtomicBoolean>
    }
}

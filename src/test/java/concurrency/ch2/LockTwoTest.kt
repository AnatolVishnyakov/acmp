package concurrency.ch2

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicBoolean
import java.util.concurrent.atomic.AtomicInteger
import kotlin.concurrent.thread

class LockTwoTest {
    @Test
    fun onlyOneThreadCanEnterAtATime() {
        val lock = LockTwo()
        val inside = AtomicInteger(0)
        val overlap = AtomicBoolean(false)
        val winnerIndex = AtomicInteger(-1)
        val winnerEntered = CountDownLatch(1)
        val releaseWinner = CountDownLatch(1)

        fun worker(index: Int) = thread(isDaemon = true, name = index.toString()) {
            lock.lock()
            try {
                if (inside.incrementAndGet() > 1) overlap.set(true)
                if (winnerIndex.compareAndSet(-1, index)) {
                    winnerEntered.countDown()
                    releaseWinner.await()
                }
                inside.decrementAndGet()
            } finally {
                lock.unlock()
            }
        }

        val first = worker(0)
        val second = worker(1)

        try {
            assertTrue(winnerEntered.await(2, TimeUnit.SECONDS))
            Thread.sleep(200)
            assertEquals(1, inside.get())
            assertFalse(overlap.get())
        } finally {
            releaseWinner.countDown()
            val winner = if (winnerIndex.get() == 0) first else second
            val loser = if (winnerIndex.get() == 0) second else first
            winner.join(2_000)
            // LockTwo не сбрасывает victim в unlock(); чтобы отпустить ждущий поток,
            // эмулируем повторный lock() победителя.
            setVictim(lock, winnerIndex.get())
            loser.join(2_000)
        }

        assertFalse(overlap.get())
        assertFalse(first.isAlive)
        assertFalse(second.isAlive)
    }

    @Test
    fun singleThreadDeadlocks() {
        val lock = LockTwo()
        val started = CountDownLatch(1)
        val finished = CountDownLatch(1)

        val worker = thread(isDaemon = true, name = "0") {
            started.countDown()
            lock.lock()
            finished.countDown()
        }

        try {
            assertTrue(started.await(2, TimeUnit.SECONDS))
            assertFalse(
                finished.await(200, TimeUnit.MILLISECONDS),
                "LockTwo не должен отпускать единственный поток"
            )
        } finally {
            setVictim(lock, 1)
            worker.join(2_000)
        }

        assertFalse(worker.isAlive)
    }

    private fun setVictim(lock: LockTwo, value: Int) {
        val field = LockTwo::class.java.getDeclaredField("victim")
        field.isAccessible = true
        field.setInt(lock, value)
    }
}

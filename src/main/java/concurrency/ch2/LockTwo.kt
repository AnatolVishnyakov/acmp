package concurrency.ch2

import java.util.concurrent.Executors
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicBoolean
import java.util.concurrent.atomic.AtomicInteger

class LockTwo {
    @Volatile
    private var victim: Int = 0

    fun lock() {
        val i = Thread.currentThread().name.toInt()
        victim = i
        while (victim == i) Thread.onSpinWait()
    }

    fun unlock() {
    }

    companion object {
        private val flag = Array(2) { AtomicBoolean() }

        @JvmStatic
        fun main(args: Array<String>) {
            val nextId = AtomicInteger(0)
            val executors = Executors.newFixedThreadPool(2) { runnable ->
                Thread(runnable, nextId.getAndIncrement().toString())
            }
            val lockOne = LockOne()

            while (true) {
                for (i in 0..1) {
                    executors.execute {
                        lockOne.lock()
                        lockOne.unlock()
                    }
                }
                executors.awaitTermination(10, TimeUnit.SECONDS)
            }
        }
    }
}
package concurrency.ch2

import java.util.concurrent.Executors
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicBoolean
import java.util.concurrent.atomic.AtomicInteger

class LockOne {

    fun lock() {
        val i = Thread.currentThread().name.toInt()
        val j = 1 - i
        flag[i].set(true)
        while (flag[j].get()) Thread.onSpinWait()
    }

    fun unlock() {
        val i = Thread.currentThread().name.toInt()
        flag[i].set(false)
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
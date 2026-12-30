package concurrency.ch2.counter.v2

import java.util.concurrent.locks.ReentrantLock

class Counter(private var value: Int) {
    private val lock = ReentrantLock()

    fun getAndIncrement(): Int {
        lock.lock()
        try {
            val temp = value
            value = temp + 1
            return value
        } finally {
            lock.unlock();
        }
    }
}
package algorithms.other.philosopher

import java.util.concurrent.TimeUnit
import java.util.concurrent.locks.ReentrantLock
import kotlin.concurrent.withLock
import kotlin.random.Random

class PhilosopherV2(val id: Int) {
    companion object {
        // 5 вилок
        private val forksV2 = Array(N) { ReentrantLock() }
    }

    private val leftFork = if (id == 0) 1 else id
    private val rightFork = if (id == 0) 0 else (id + 1) % N
    private var countThinking = 0
    private var countEating = 0

    fun eat() {
        countEating += 1
        Thread.sleep(Random.nextLong(0, 10))
    }

    fun think() {
        countThinking += 1
        Thread.sleep(Random.nextLong(0, 10))
    }

    /**
     * Проблемы:
     * - Голодание философов.
     */
    fun run() {
        fils.execute {
            val start = System.currentTimeMillis()
            while (true) {
                if (System.currentTimeMillis() - start > maxTime) {
                    println("""::[$id]:: eating: $countEating thinking: $countThinking""")
                    break
                }
                val lf = forksV2[leftFork]
                val rf = forksV2[rightFork]

                lf.withLock {
                    rf.withLock {
                        eat()
                    }
                }
                think()
            }
        }
    }
}

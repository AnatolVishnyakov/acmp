package algorithms.concurrency.philosopher

import java.util.concurrent.locks.ReentrantLock
import kotlin.concurrent.withLock
import kotlin.random.Random

class PhilosopherV2(val id: Int) {
    companion object {
        // 5 вилок
        private val forksV2 = Array(N) {
            // fair = true решает проблему голодания
            ReentrantLock(true)
        }
    }

    private val leftFork = if (id == 0) 1 else id
    private val rightFork = if (id == 0) 0 else (id + 1) % N
    private var countThinking = 0
    private var countEating = 0

    fun eat() {
        countEating += 1
        Thread.sleep(Random.nextLong(0, 5))
    }

    fun think() {
        countThinking += 1
        Thread.sleep(Random.nextLong(0, 5))
    }

    fun run() {
        fils.execute {
            val start = System.currentTimeMillis()
            while (true) {
                val lf = forksV2[leftFork]
                val rf = forksV2[rightFork]

                lf.withLock {
                    rf.withLock {
                        eat()
                    }
                }
                think()

                if (System.currentTimeMillis() - start > maxTime) {
                    println("""::[$id]:: eating: $countEating thinking: $countThinking""")
                    break
                }
            }
        }
    }
}

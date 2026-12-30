package algorithms.concurrency.philosopher

import kotlin.random.Random

// Проблема: голодание философов
class PhilosopherV1(val id: Int) {
    companion object {
        // 5 вилок
        private val forksV1 = Array(N) { Any() }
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

    fun run() {
        val start = System.currentTimeMillis()
        while (true) {
            if (System.currentTimeMillis() - start > maxTime) {
                println("""::[$id]:: eating: $countEating thinking: $countThinking""")
                break
            }
            synchronized(forksV1[leftFork]) {
                synchronized(forksV1[rightFork]) {
                    eat()
                }
            }
            think()
        }
    }
}
package algorithms.other

import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors
import java.util.concurrent.locks.ReentrantLock
import kotlin.concurrent.withLock
import kotlin.random.Random

/**
 * Задача об обедающих философах была придумана Э. У. Дейкстрой, пионером конкурентности,
 * чтобы прояснить понятия взаимной блокировки и свободы от голодания.
 *
 * Представьте пятерых философов, которые всю жизнь только размышляют и пируют.
 * Они сидят вокруг круглого стола на пяти стульях.
 * На столе большое блюдо риса.
 * Но есть только пять палочек (в оригинальной формулировке — вилок).
 * Каждый философ размышляет.
 *
 * Проголодавшись, он садится и берёт две палочки, ближайшие к нему.
 * Если философу удалось взять обе палочки, он может некоторое время есть.
 * Закончив есть, он кладёт палочки и снова начинает размышлять.
 * */
private const val N = 5

// 5 философов
private val fils: ExecutorService = Executors.newFixedThreadPool(N)

// 5 вилок
private val forksV1 = Array(N) { Any() }
private val forksV2 = Array(N) { ReentrantLock() }

private val maxTime = Random.nextLong(10_000)
    .also { println("Timer: $it") }

private object Thinking {
    @JvmStatic
    fun main(args: Array<String>) {
        for (i in 0..<N) {
            val phil = Philosopher(i)
//            phil.runV1()
            phil.runV2()
        }
        fils.shutdown()
    }
}

class Philosopher(val id: Int) {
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
    fun runV1() {
        fils.execute {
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

    /**
     * Проблемы:
     * - Голодание философов.
     */
    fun runV2() {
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
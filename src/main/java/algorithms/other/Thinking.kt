package algorithms.other

import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors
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
const val N = 5

object Thinking {
    // 5 философов
    val fils: ExecutorService = Executors.newFixedThreadPool(N)

    // 5 вилок
    val forks = Array(N) { Any() }

    @JvmStatic
    fun main(args: Array<String>) {
        for (i in 0..<N) {
            val phil = Philosophy(i)
            fils.execute {
                val start = System.currentTimeMillis()
                val id = phil.id
                while (true) {
                    if (System.currentTimeMillis() - start > 5_000) {
                        println("[$id] reading: ${phil.countReading} eating: ${phil.countEating}")
                        break
                    }
//                    println("[$id] Try leftFork: ${phil.leftFork}")
                    synchronized(forks[phil.leftFork]) {
//                        println("[$id] Try rightFork: ${phil.rightFork}")
                        synchronized(forks[phil.rightFork]) {
                            phil.eat()
                        }
                    }
                    phil.think()
                }
            }
        }
        fils.shutdown()
    }
}

// Вилки - массив из N мьютексов mutex[N]</br>
// Философы - N потоков (или задач), каждый знает свой индекс i</br>
// Вилки философа i - forks[i] и forks[(i+1) % N]</br>
class Philosophy(val id: Int) {
    val leftFork = if (id == 0) 1 else id
    val rightFork = if (id == 0) 0 else (id + 1) % N
    var countReading = 0
    var countEating = 0

    fun eat() {
//        println("[$id] eating...")
        countEating += 1
        Thread.sleep(Random.nextLong(0, 10))
    }

    fun think() {
//        println("[$id] thinking...")
        countReading += 1
        Thread.sleep(Random.nextLong(0, 10))
    }
}
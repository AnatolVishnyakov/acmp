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
            fils.execute {
                val phil = Philosophy(i)
                while (true) {
                    synchronized(forks[phil.leftFork]) {
                        synchronized(forks[phil.rightFork]) {
                            phil.eat()
                        }
                    }
                    phil.read()
                }
            }
        }
    }
}

// Вилки - массив из N мьютексов mutex[N]</br>
// Философы - N потоков (или задач), каждый знает свой индекс i</br>
// Вилки философа i - forks[i] и forks[(i+1) % N]</br>
class Philosophy(val id: Int) {
    val leftFork = id
    val rightFork = if (id + 1 >= N) 0 else id + 1

    fun eat() {
        println("Eating: $id")
        Thread.sleep(Random.nextLong(0, 2_000))
    }

    fun read() {
        println("Reading: $id")
        Thread.sleep(Random.nextLong(0, 2_000))
    }
}
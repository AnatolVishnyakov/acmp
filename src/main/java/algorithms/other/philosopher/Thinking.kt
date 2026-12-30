package algorithms.other.philosopher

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
internal const val N = 5

// 5 философов
val fils: ExecutorService = Executors.newFixedThreadPool(N)

internal val maxTime = 5_000
    .also { println("Timer: $it") }

private object Thinking {
    @JvmStatic
    fun main(args: Array<String>) {
        println("Philosophers: $N")
        if (N < 2) {
            println("Philosophers: Maximum number is less than 1")
            return
        }
        for (i in 0..<N) {
//            PhilosopherV1(i).run()
            PhilosopherV2(i).run()
        }
        fils.shutdown()
    }
}
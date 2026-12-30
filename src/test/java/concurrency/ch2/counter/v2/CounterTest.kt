package concurrency.ch2.counter.v2

import org.jetbrains.kotlinx.lincheck.annotations.Operation
import org.jetbrains.kotlinx.lincheck.check
import org.jetbrains.kotlinx.lincheck.strategy.stress.StressOptions
import org.junit.jupiter.api.Test

class CounterTest {
    private val counter = Counter(value = 0)

    @Operation
    fun getAndIncrement(): Int = counter.getAndIncrement()

    @Test
    fun getAndIncrementIsAtomic() {
        StressOptions().check(this::class)
    }
}

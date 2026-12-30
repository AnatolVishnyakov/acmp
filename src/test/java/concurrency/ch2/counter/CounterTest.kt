package concurrency.ch2.counter

import concurrency.ch2.counter.v1.Counter
import org.jetbrains.kotlinx.lincheck.annotations.Operation
import org.jetbrains.kotlinx.lincheck.check
import org.jetbrains.kotlinx.lincheck.strategy.managed.modelchecking.ModelCheckingOptions
import org.junit.jupiter.api.Test

class CounterTest {
    private val counter = Counter(value = 0)

    @Operation
    fun getAndIncrement(): Int = counter.getAndIncrement()

    @Test
    fun getAndIncrementIsAtomic() {
        ModelCheckingOptions().check(this::class)
    }
}

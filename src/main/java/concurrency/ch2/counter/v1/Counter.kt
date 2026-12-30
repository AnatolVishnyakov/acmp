package concurrency.ch2.counter.v1

class Counter(private var value: Int) {
    fun getAndIncrement(): Int {
        val temp = value;
        value = temp + 1;
        return value
    }
}
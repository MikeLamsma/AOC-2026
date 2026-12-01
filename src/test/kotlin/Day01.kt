import org.junit.jupiter.api.Test
import util.readInputAsInt
import kotlin.test.assertEquals

private fun solve(
    input: List<Int>,
    order: Comparator<Map.Entry<Int, Int>>,
) = input
    .groupingBy { it }
    .eachCount()
    .entries
    .sortedWith(order)
    .take(3)
    .map { it.key }
    .reduce { acc, result -> acc * result }

class Day01 {
    @Test
    fun testTask1Example() {
        val expected = 186276
        val input = readInputAsInt("day01example")
        val answer = solve(input, compareByDescending { it.value })
        assertEquals(expected, answer)
    }

    @Test
    fun testTask1() {
        val input = readInputAsInt("day01")
        val answer = solve(input, compareByDescending { it.value })
        assertEquals(99912526, answer)
    }

    @Test
    fun testTask2Example() {
        val expected = 193050
        val input = readInputAsInt("day01example")
        val answer = solve(input, compareBy { it.value })
        assertEquals(expected, answer)
    }

    @Test
    fun testTask2() {
        val input = readInputAsInt("day01")
        val answer = solve(input, compareBy { it.value })
        assertEquals(544753692, answer)
    }
}

import util.readInput
import kotlin.test.Test
import kotlin.test.assertEquals

private val waypointPattern = "roygbv".repeat(1_000)

private fun solve(program: String) =
    waypointPattern
        .foldIndexed(Triple(0, 0, 0)) { waypointIndex, acc, waypoint ->
            val (distance, programIndex, lastIndex) = acc
            when {
                programIndex == program.length -> acc
                waypointIndex == 0 && program.first() == waypoint -> acc
                waypoint == program[programIndex] -> Triple(distance + waypointIndex - lastIndex, programIndex + 1, waypointIndex)
                else -> acc
            }
        }.first

class Day02 {
    @Test
    fun testTask1Example1() {
        val expected = 16
        val answer = solve("obbvb")
        assertEquals(expected, answer)
    }

    @Test
    fun testTask1Example2() {
        val expected = 11
        val answer = solve("roygbv")
        assertEquals(expected, answer)
    }

    @Test
    fun testTask1Example3() {
        val expected = 30
        val answer = solve("vbgyor")
        assertEquals(expected, answer)
    }

    @Test
    fun testTask1Example4() {
        val expected = 35
        val answer = solve("vvvvvv")
        assertEquals(expected, answer)
    }

    @Test
    fun testTask1() {
        val input = readInput("day02")
        val answer = solve(input.single())
        assertEquals(3564, answer)
    }
}

fun main() {
    fun part1(input: List<String>): Int {
        val ids = input.map(String::toInt)
        val idCounts = ids.groupingBy { it }.eachCount().toList().sortedByDescending { (_, value) -> value }.toMap()
        val mostCommon = idCounts.entries.take(3).associateBy({ it.key }, { it.value }).keys.toList()
        return mostCommon[0] * mostCommon[1] * mostCommon[2]
    }

    fun part2(input: List<String>): Int {
        val ids = input.map(String::toInt)
        val idCounts = ids.groupingBy { it }.eachCount().toList().sortedBy { (_, value) -> value }.toMap()
        val leastCommon = idCounts.entries.take(3).associateBy({ it.key }, { it.value }).keys.toList()
        return leastCommon[0] * leastCommon[1] * leastCommon[2]
    }

    // Test if implementation meets criteria from the description, like:
    // check(part1(listOf("test_input")) == 1)

    // Or read a large test input from the `src/Day01_test.txt` file:
    val testInput = readInput("Day01_test")
    check(part1(testInput) == 186276)

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("Day01")
    part1(input).println()
    part2(input).println()
}
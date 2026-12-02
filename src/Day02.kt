fun main() {
    fun part1(input: List<String>): Int {
        val program = input[0].toMutableList()
        val waypoints = sequenceOf('r', 'o', 'y', 'g', 'b', 'v').repeat()
        var distance = 0
        while (program.isNotEmpty()) {
            loop@ for ((i, value) in waypoints.withIndex()) {
                if (i == 0) continue@loop // start at a red waypoint
                val instruction = program.firstOrNull() ?: break@loop
                if (value == instruction) program.removeFirst()
                distance = i
                continue@loop
            }
        }
        return distance
    }

    fun part2(input: List<String>): Int {
        val program = input[0].toMutableList()
        val rainbow = listOf('r', 'o', 'y', 'g', 'b', 'v')
        val waypoints = rainbow.asSequence().repeat()
        var distance = 0
        while (program.isNotEmpty()) {
            loop@ for ((i, value) in waypoints.withIndex()) {
                if (i == 0) continue@loop
                // following is dependent on what letters are included in the input
                val instruction = program.firstOrNull { it == 'r' } ?: program.firstOrNull { it == 'v' }
                ?: program.firstOrNull { it == 'g' } ?: program.firstOrNull { it == 'y' }
                ?: program.firstOrNull { it == 'o' } ?: break@loop
                if (value == instruction) program.remove(instruction)
                distance = i
                println(program)
                continue@loop
            }
        }
        return distance
    }

    check(part1(listOf("obbvb")) == 16)
//    check(part2(listOf("rybryb")) == 32)

    val input = readInput("Day02")
    print("Day 1: ")
    part1(input).println()
    print("Day 2: ")
    part2(input).println()
}

fun <T> Sequence<T>.repeat() = sequence { while (true) yieldAll(this@repeat) }
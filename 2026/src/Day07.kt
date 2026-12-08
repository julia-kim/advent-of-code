fun main() {
    fun part1(input: List<String>): String {
        val locationInstructions = input.toMutableList()
        val coords: MutableMap<String, Pair<Int, Int>> = mutableMapOf()
        var shovel: Pair<Int, Int>? = null
        locationInstructions.filter { it.contains("is at") }.forEach { line ->
            val (sequence, _, _, coordinates) = line.split(" ")
            coords[sequence] = coordinates.split(",", limit = 2).let { it.first().toInt() to it.last().toInt() }
        }
        locationInstructions.removeAll { it.contains("is at") }
        while (shovel == null) {
            locationInstructions.forEach { line ->
                if (coords.containsKey(line.split(" ").first())) return@forEach
                if (line.contains("from")) {
                    val (firstSequence, _, coordinates, _, secondSequence) = line.split(" ")
                    val (x, y) = coordinates.split(",").map { it.toInt() }
                    val secondSeqCoords = coords[secondSequence] ?: return@forEach
                    coords[firstSequence] = x + secondSeqCoords.first to y + secondSeqCoords.second
                }
                if (line.contains("between")) {
                    val words = line.split(" ")
                    val sequence = words[0]
                    val firstSequence = words[3]
                    val secondSequence = words[5]
                    val firstSeqCoords = coords[firstSequence] ?: return@forEach
                    val secondSeqCoords = coords[secondSequence] ?: return@forEach
                    coords[sequence] =
                        ((secondSeqCoords.first - firstSeqCoords.first) / 2 + firstSeqCoords.first) to ((secondSeqCoords.second - firstSeqCoords.second) / 2 + firstSeqCoords.second)
                }
            }
            if (coords["SHOVEL"] != null) {
                shovel = coords["SHOVEL"]
            }
        }
        return coords["SHOVEL"].toString()
    }

    fun part2(input: List<String>): String {
        return "x marks the spot"
    }

    val testInput = readInput("Day07_test")
    check(part1(testInput) == "(10185, 13797)")

    val input = readInput("Day07")
    part1(input).println()
    part2(input).println()
}
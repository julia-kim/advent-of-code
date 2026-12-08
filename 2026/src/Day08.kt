fun main() {
    fun part1(parameters: List<String>): String {
        val seed = parameters[0].split(" ").last().trim().toMutableList()
        val passwordStart = parameters[1].split(" ").last().toInt()
        val passwordLength = parameters[2].split(" ").last().toInt()
        var i = 0
        while (seed.size < (passwordStart + passwordLength)) {
            val letters = seed.subList(i, i + 1 + i).reversed()
            seed.addAll(letters)
            println("step ${i + 1}: " + seed.joinToString(""))
            i++
        }
        val password = seed.subList(passwordStart - 1, passwordStart - 1 + passwordLength).joinToString("")
        println(password)
        return password
    }

    fun part2(parameters: List<String>): String {
        return ""
    }

    val testInput = readInput("Day08_test")
    check(part1(testInput) == "dceacbed")

    val input = readInput("Day08")
    part1(input).println()
    part2(input).println()
}
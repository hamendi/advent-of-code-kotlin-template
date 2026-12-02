fun main() {
    fun part1(input: List<String>): Int {
        val counts: Map<String, Int> = input.groupingBy { it }.eachCount()
        val sorted = counts.entries.sortedByDescending { it.value }
        return sorted
            .take(3)
            .map { (value, _) -> value.toInt() }
            .fold(1, Int::times)
    }

    fun part2(input: List<String>): Int {
        val counts: Map<String, Int> = input.groupingBy { it }.eachCount()
        val sorted = counts.entries.sortedBy { it.value }
        return sorted
            .take(3)
            .map { (value, _) -> value.toInt() }
            .fold(1, Int::times)
    }

    // Test if implementation meets criteria from the description, like:
    check(part1(listOf("1", "2", "2", "3", "3", "3", "4", "4", "4", "4")) == 4 * 3 * 2)
    check(part2(listOf("1", "2", "2", "3", "3", "3", "4", "4", "4", "4")) == 1 * 2 * 3)

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("Day01")
    println("----result-part-1----")
    part1(input).println()
    println("----result-part-2----")
    part2(input).println()
}

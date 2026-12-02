fun main() {
    fun part1(input: String): Int {
        val robotPattern = "roygbv"
        var robotPosition = 0
        var distanceTotal = 0
        for (c in input) {
            val target = robotPattern.indexOf(c)
            if (target < 0) {
                continue
            }
            val distance = target - robotPosition
            distanceTotal += if (distance > 0) {
                distance 
            } else {
                distance + robotPattern.length
            }
            robotPosition = target
        }
        return distanceTotal
    }

    //fun part2(input: String): Int {
    //    return 0 //TODO
    //}

    // Test if implementation meets criteria from the description, like:
    check(part1("obbvb")  == 16) { part1("obbvb").toString() }
    check(part1("roygbv") == 11) { part1("roygbv").toString() }
    check(part1("vbgyor") == 30) { part1("vbgyor").toString() }
    check(part1("vvvvvv") == 35) { part1("vvvvvv").toString() }

    // Read the input from the `src/Day02.txt` file.
    val input = readInputToString("Day02")
    println("----result-part-1----")
    part1(input).println()
    //println("----result-part-2----")
    //part2(input).println()
}

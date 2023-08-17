fun main() {
    val strings = arrayListOf("text1","text1","text2","text3","text4")
    println(strings.last())
    println(strings.first())
    println(strings.reversed())
    println(strings.getOrNull(5))

    val nums = listOf(1,3,3,5)
    println(nums.max())

   // println(strings .zip(1..strings.size-1))
    val merged = listOf(strings, strings)
    println(merged)

    val combined = strings + nums
    println(combined)

    val union = strings.union(listOf("text1", "text2"))
    println(union)

    val noDubs = strings.distinct()
    println(noDubs)

    val newList = strings.toMutableList()
}

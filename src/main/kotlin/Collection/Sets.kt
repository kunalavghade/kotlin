fun main() {
    val list = listOf(1, 2, 4, 25, 2, 31, 1, 3, 3, 1, 21, 23)
    var set = mutableSetOf(*list.toTypedArray())
    // add element into set
    println(set)
    set.add(123)
    set.addAll((1..20))
    println(set.remove(4))
    println(set)
    println(set.filter { it % 2 != 0 })
    val addlist = set.map { it+100 }
    println(addlist)
}
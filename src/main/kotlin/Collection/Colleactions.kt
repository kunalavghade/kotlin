fun main() {
    val setInts = setOf(1,3,3,10,4,2,6)
    println(setInts.filter { it%2 != 0 })

    val mutaleMap = mutableMapOf(
        1 to Movie("Pirates of Caribbean", "adventure", 300),
        5 to Movie("Avengers", "fantasy", 200),
        2 to Movie("Interstellar", "si-fi", 400),
        4 to Movie("Dragon ball", "adventure", 250)
        )

    println(mutaleMap.filter{ it.value.type == "adventure" && it.value.ticket > 250 }.map { it.value.ticket })
    val prices =  mutaleMap.map{ it.value. ticket }
    println(prices)
    println(mutaleMap.filter { it.value.ticket >= 250 })
    println(mutaleMap.filter { it.value.type == "adventure" })

    val ints = arrayOf(1,2,3,4,5)
    // val add10List : MutableList<Int> = mutableListOf()
    val add10List  = ints.map{ it + 10}
    println(add10List)

}

data class Movie(val name: String, val type: String, val ticket : Int)
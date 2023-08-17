// sequences -> working with large collections

fun main() {
    val mutaleMap = mutableMapOf(
        1 to Movie("Pirates of Caribbean", "adventure", 300),
        5 to Movie("Avengers", "fantasy", 200),
        2 to Movie("Interstellar", "si-fi", 400),
        4 to Movie("Dragon ball", "adventure", 250)
    )

    println(mutaleMap.asSequence().filter { it.value.name.contains("ll") &&  it.value.ticket >= 250 }
        .map { it.value.name }.toList())


    // with sequence
    val op = listOf(1,1,12,12,12,3,213,12,31,23,21,3,213,123,42,534,6,561231231,45,7,45,62,12,23,122,1,2123123,12,312,3,123,12,312,3,123)
        .asSequence().filter { print("Filtering $it "); it%2 == 1 }.map { println("mapping $it"); it.toString().length }.toSet().toList()
    println(op)
    // without sequence
    listOf(1,1,12,12,12,3,213,12,31,23,21,3,213,123,42,534,6,561231231,45,7,45,62,12,23,122,1,2123123,12,312,3,123,12,312,3,123)
        .filter { print("Filtering $it "); it%2 == 1 }.map { println("mapping $it"); it.toString().length }.toSet().toList()

}
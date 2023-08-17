fun main() {
    for (i in 1..10)
    print("$i ")
    println()
    for (i in 'a'..'z' step 2)
        print("$i ")
    println()

    var range = 0.1 .. 100.0
    println(range.toString())


    for (i in (1..100).reversed().filter { i -> i != 50 }) {
        print("$i ")
    }
    println()

//    for (i in "ABD".."XYZ")
//        print("$i ")
//    println()
}
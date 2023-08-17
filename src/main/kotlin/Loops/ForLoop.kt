fun main() {
    val range = 1..5
    val range1 = 5.downTo(1)
    val charRange = 'a'..'z'
    val stringRange = "ABD".."XYZ"
    for(i in  range)
        print("$i ")
    println()
    for(i in  charRange)
        print("$i ")
    println()

    for (i in 1 until 10)
        print("$i ")
    println()

    val s = "Calfus Technology"
    for(i in s)
        print("$i ")
    println()

    for(i in s.indices)
        print("${s[i]} ")
    println()

}
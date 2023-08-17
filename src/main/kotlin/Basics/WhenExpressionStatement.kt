package Basics

fun main() {
    val a = "M"
    var  b = when(a) {
        "M" -> "Male"
        "F" -> "Female"
        else -> {
            "unknown val"
        }
    }

    println(b)

    val num = 10
    val ans = when {
        ( num == 10  ) -> "Bigger"
         ( num < 100  ) -> "Smaller Than 100"
        else  ->  "Error"
    }
    println( ans )

    val age = 16
    println(
        when(age) {
            in 12..18 -> "teenager"
            in 0.. 12 -> "Child"
            else -> "old"
        }
    )
}
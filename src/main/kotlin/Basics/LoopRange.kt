package Basics

fun main() {
    for(i in 1..10)
        print(" ${i}")

    println("\nrevesed")
    for(i in 10 downTo 1)
        print(" ${i}")

    println("\nsteps")
    for(i in 10 downTo 1 step 2)
        print(" ${i}")


}
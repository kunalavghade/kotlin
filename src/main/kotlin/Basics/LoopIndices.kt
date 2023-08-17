package Basics

fun main() {
    val names = listOf("asd","asdasd","sdsad")
    for(idx in names.indices)
        println("${names[idx]} at ${idx} index")

    println("reversed")
    for(idx in names.indices.reversed())
        println("${names[idx]} at ${idx} index")
}
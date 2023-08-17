package Basics

fun main() {

    var a = D(1, "asda")
    var b = D(2, "asdasa")
    var c = D(3, "asasdda")

    printD(a,b,c)
    var arr = arrayOf(a,b,c)
    // User * (spread Operator) to unpack array
    printD(*arr)
    var arr2 = arrayOf(*arr, *arr, *arr)
    printD(*arr2)
}

// use varagrs
fun printD(vararg d : D) {
    for(i in d) {
        println("${i.num1} ${i.code}")
    }
}

data class D(val num1: Int, val code : String)


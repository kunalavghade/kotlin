package Basics
fun main() {
    println("asasdFASdDASasdasasadsdddDd".capi())
}

fun String.capi() = substring(0,1).uppercase()+ substring(1).lowercase();

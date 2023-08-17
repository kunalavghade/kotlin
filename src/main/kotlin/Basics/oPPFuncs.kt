package Basics

fun main() {
    greet()
    greet("kunal")
    println(add(num2 = 5))
    foo { println("bar invoked") }
}

fun greet() {
    println("Hello 👍")
}

fun greet(name: String ) {
    println("Hello ${name}")
}

fun add(num1 : Int = 0, num2 : Int = 0): Int {
    return num1 + num2
}

// function as arguments
fun foo(bar: ()-> Unit) {
    println("foo invoked")
    bar()
}
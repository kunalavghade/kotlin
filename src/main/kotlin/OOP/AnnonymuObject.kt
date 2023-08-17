fun main() {
    doSometing(object : TestInterface {
        override fun printSomething(i: Int) {
            println("values sqr is ${i}")
        }
    })
}

interface TestInterface{
    fun printSomething(i : Int)
}

fun doSometing(intr : TestInterface) {
    intr.printSomething(21);
}
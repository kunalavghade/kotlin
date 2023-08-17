fun main() {
    var b =Derived("text")
    b.printModel()
    b.hello()
}
abstract class Base(val str : String ) {
    open fun printModel() = println("The Base Model Name ${str}")
    abstract  fun hello() : Unit
}

class Derived(str: String) : Base(str) {
    // make final to remove overriding
    final override fun printModel() = println("The Child Model ${str}")
    override fun hello() {
        print("Hello There !")
    }
}

object TestInternal{
    fun testMothod() = println("Internal Accesss !")
}
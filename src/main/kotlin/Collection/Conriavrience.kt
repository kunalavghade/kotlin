open class Father{}

class Son: Father(){}

interface FamilyCare<T> {
    fun dance(father: T)
}

class Family<T: Father> (val cost: Int, val fc : FamilyCare<T>){
    fun work(i: Int) = i.toString()
}

fun main() {
    val tree = object : FamilyCare<Son> {
        override fun dance(father: Son) {
            println("Dancing !")
        }
    }
    val son = Family<Son>(123, tree)
}
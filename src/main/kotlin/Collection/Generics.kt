import java.lang.StringBuilder

fun main() {
//    println( mutableListOf("hello", "there", "!" ))
    val lst = mutableListOf(1,2,12,3,213,1 )
//        lst.printCollectionInt()

  if(lst is List<*>) {
      println("Statement Executed Due to Same instance of class")
  }

//    append(StringBuilder("String1 "), StringBuilder("String2"))
}


fun <T> append(item1: T, item2 : T)
    where T: CharSequence, T: Appendable {
        println("Res := ${item1.append(item2)}")
    }

fun <T> println(collection: List<T>) {
    for(i in collection)
        print("$i ")
    println()
}

fun <T> List<T>.printCollection() {
    for(i in this)
        print("$i ")
    println()
}
// restrict type
fun <T: Number> List<T>.printCollectionInt() {
    for(i in this)
        print("${i.toString()} ")
    println()
}
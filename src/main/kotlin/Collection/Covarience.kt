fun main() {
    val  shortList : List<Short> = listOf(1,3,5,6,1,5)
    convertToInt(shortList)
}

fun convertToInt(collection: List<Number>) {
    for(num in  collection)
        print("$num ")
}

open class Flower{

}
class Rose: Flower(){

}

class Garden<out T: Flower>{
    // invariant class to make covariant use out
    val flowers: List<T> = listOf()

    fun pick(i: Int) : T = flowers.get(i)


    // unable to take input
//    fun plat(flower: T) { }

}

fun waterGrurden(garden: Garden<Flower>) {

}
fun tendGurden(garden: Garden<Rose>) {
    waterGrurden(garden)
}
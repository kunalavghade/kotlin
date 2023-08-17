import java.math.BigDecimal

fun main() {
    val list : List<Any> = listOf("asd", 213, BigDecimal(123.12), "adas")
    val bigDecimal = getElementOfType<String>(list)
    for( i in bigDecimal)
        println(i)
}

inline fun <reified T> getElementOfType(list : List<Any>): List<T> {
    var newList: MutableList<T> = mutableListOf()
    for(e in list)
        if(e is T)
            newList.add(e)
    return newList;
}
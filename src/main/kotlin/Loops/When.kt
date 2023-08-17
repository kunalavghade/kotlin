import java.math.BigDecimal

fun main() {
    var num  = 150
    when(num) {
        in 100..199 -> println("100")
        200, 300 -> println("200")
        else -> println("not known")
    }

    // expression
    val y = 10
    num = 100
    when(num) {
        y + 80 -> println("100")
        y + 900 -> println("200")
        else -> println("not known")
    }

    val obj1 :Any =  "text"
    val obj2 :Any =  BigDecimal(12.12)
    val obj3 :Any =  234

    println(solveAny(obj1))
    println(solveAny(obj2))
    println(solveAny(obj3))
}

fun solveAny(v : Any) : Any {
    return  when(v) {
        is String -> v.uppercase()
        is BigDecimal -> 123
        is Int -> 100
        else -> -1
    }
}
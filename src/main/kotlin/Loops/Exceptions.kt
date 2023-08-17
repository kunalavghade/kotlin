import java.lang.IllegalArgumentException

fun main() {
    println(getNumber(null) ?: throw IllegalArgumentException("Number format is wrong"))
}

fun getNumber(str: String?): Int? {
    return try {
//        (str ?: 0).toString()
        Integer.parseInt(str)
    }
    catch (e: NumberFormatException) {
        null
    }
    finally {
        println("Finally Executed")
    }
}
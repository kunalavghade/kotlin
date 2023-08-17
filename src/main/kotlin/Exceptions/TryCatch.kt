import kotlin.Exception

fun main() {
    print(convert("null"))
}

fun convert(string: String?): Int {
    return try{
        string?.toInt() ?: -1
    }
    catch (e : Exception) {
        e.printStackTrace()
        0
    }
}
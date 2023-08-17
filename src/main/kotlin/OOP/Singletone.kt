import java.time.Year
import java.util.Objects

fun main() {
    println(Company.TestToConvertString(123123) )
    print(cls.access())
}

object Company{
    fun TestToConvertString(i : Int) = i.toString()
}

class cls{
    companion object{
        private var num : Int = 9182312
        fun access(): Int {
            return this.num
        }
    }
}

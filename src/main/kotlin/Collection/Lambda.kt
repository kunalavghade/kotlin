import java.lang.StringBuilder

fun main() {
    run ({ println("Lambda called") })
    val test = listOf(LambdaTestCls("one", 1),
        LambdaTestCls("Two", 2),
        LambdaTestCls("Three", 3))

    println(test.minBy ({ e: LambdaTestCls -> e.num }).toString()) // find smalled num
    var num = 10
    run {
        num +=16
        println(num)
    }
    println(countTo100LambdaApply())
    println(
        test.forEach { i -> i.str != "one"
        }.toString()
    )

}

fun countTo100(): String {
    val numbers = StringBuilder()
    for (i in 1..99)
        numbers.append("$i, ")
    return numbers.append(100).toString()
}

fun countTo100Lambda(): String =
    with(StringBuilder()) {
        for (i in 1..99)
            this.append("$i, ")
        append(100).toString()
    }

fun countTo100LambdaApply(): String =
    StringBuilder().apply{
        for (i in 1..99)
            this.append("$i, ")
        append(100)
    }.toString()


data class LambdaTestCls(val str :String, val num : Int)
package Basics

fun main() {
    var arr =  arrayOf<String> (
        "asd", "asds", "asdas"
    )
    println(arr.contentToString())
    println(arr[2])
    println(arr.size)
    if("asd" in arr)
        println("Found asd")

    var arryOfNulls = arrayOfNulls<String>(15)
    println(arryOfNulls.contentToString())

}
package Basics

fun main() {
    val names = listOf("asd","asdasd","sdsad")
    val nums = intArrayOf(1,3,4,5,6,7)

    for (name in names)
        print("${name.replaceFirst(name[0], 'x', true)} ")

    println()
    for(i in nums)
        print("${i} ")

    println("for each")
    names.forEach{
        print(it.uppercase()+" ")
    }
}
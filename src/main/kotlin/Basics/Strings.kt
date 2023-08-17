package Basics

fun main() {
    var name = "Calfus"
    println(name.length)
    println(name.uppercase())
    println(name.lowercase())
    println(name[0])
    println(name[4])
    println("".isEmpty())
    var age = 20;
    name += " "+age;
    println(age)
    var email = """
        asdasda 
        adsa %s
        asdas
        asd
        a
    """.trimIndent()
    println(email.format("inserted"))
}
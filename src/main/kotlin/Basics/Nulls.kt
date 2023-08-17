package Basics

fun main(){
    var name = "Calfus"
    println(name.uppercase())

    // add ? to make null
    var surname : String? = "nas"
    println(surname?.uppercase())
    surname = null
    println(surname)
}
package Basics

fun main() {
    val emp1 = Employee("Suneet")
    val emp2 = Employee("Suneet")

    println(emp1 == emp2)      //false
    println(emp1.equals(emp2)) //false
    println(emp1 === emp2)     //false

    println(emp1.name == emp2.name)       //true
    println(emp1.name.equals(emp2.name))  //true
    println(emp1.name === emp2.name)
}

data class Employee (val name: String){}


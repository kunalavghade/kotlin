package Basics

fun main() {
    var name1 = "as" //  string pool
    var name2 = "as"
    var name4 = String(name1.toCharArray());

    println("Name 1 ==  Name 4 : ${(name2 == name4)}")

    // compares location and content
    println("Name 1 ===  Name 4 : ${(name2 === name4)}")

    println("Name1 equals Name2 : ${name1.equals(name2)}");

}
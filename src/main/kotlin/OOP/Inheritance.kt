
// Consideration Default access is public and final type
fun main() {
    var kid = Child("Bob", "Builder")
    println("${kid.name} ${kid.surname}")
}
// open to remove final
open class Parent(val surname:String){}

class Child(var name: String, surname: String): Parent(surname) {}
/*
class Child: Parent{
//    var name = ""
    constructor(var name: String, surname: String): super(surname) {
    */
/* this.name= name *//*

    }
}*/

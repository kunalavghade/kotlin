fun main() {
//    val e = Emp2("Kunal")
//    println(e.getName())
    val e2 = Emp4("kunal", false)
    println(e2.fullTime)
    println(e2.name)
}
/*
private class Emp1 constructor(name: String ){
    private val name: String
    init{
        this.name = name
    }
    fun getName1(): String{
        return this.name
    }
}
*/
/*
// small syntax
private class Emp2 (val name : String) {
    fun getName(): String{
        return this.name
    }
}
*/

/*
// Multiple Constructor
class Emp3(val name : String) {
    var fullTime : Boolean = true
    constructor(name: String, fullTime: Boolean) : this(name){
        this.fullTime = fullTime
    }

}*/
// Constructor with default value
class Emp4(val name: String, var fullTime: Boolean = true) {}
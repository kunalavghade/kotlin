fun main() {
    for (d in Department.values()) {
        d.info()
    }
    Department.HR.info()
}
enum class Department(val full:String, val id : Int ){
    HR("Human Resource", 12), SWE("Software Engineer", 312),
    DE("Data Engineer",22), ACC("Accountant", 21);
    // add ; to add funs
    fun info(){
        println("$full's id is $id")
    }
}
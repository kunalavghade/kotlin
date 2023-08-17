fun main() {
    var a = Impl()
    a.baseIntrFun("asd")
    a.derivedIntrFun("asd")
}

interface BaseInterface {
    fun baseIntrFun(str: String) : String
    val baseProp : Int
}

interface DerivedInterface{
    val derivedProp : Int
    fun derivedIntrFun(str: String) : String
}

class Impl : BaseInterface, DerivedInterface{
    override fun baseIntrFun(str: String): String {
        return "base"
    }

    override val baseProp: Int =  1
    override val derivedProp: Int = 1

    override fun derivedIntrFun(str: String): String {
        return  "derived"
    }
}
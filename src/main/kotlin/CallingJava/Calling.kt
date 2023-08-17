package CallingJava

import javacode.JavaClass
import java.time.LocalDate

fun main() {
    var jc = JavaClass(12, "Class1", LocalDate.now())
    println(jc)
    jc.name = "changed_name"
    println(jc)

}
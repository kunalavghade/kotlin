import java.io.File

fun main() {
    var reader = File("code.txt").reader()
    for(i in reader.readLines())
        println(i)

    // read line by line
    File("code.txt").reader().forEachLine {
        println(it)
    }
}
fun main() {
    var a = A(true)
    a.isOk = false
    print(a.isOk)
}

private class A(isOk : Boolean ) {
    var isOk  = isOk
        set(value) {
            println("Costume Set Called !")
            field = value
        }
        get() {
            println("Costume Get Called !")
            return field
        }
}
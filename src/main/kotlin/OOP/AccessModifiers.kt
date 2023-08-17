/*
    default is public
    private -> same file

    Modifiers   |   kotlin      |  java
    private     |   same file   |  only class
    protected   |
    public      |
    internal    |
 */

fun main() {
    var emp = Emp("as")
    print(emp)
}

private class Emp(s: String) {}
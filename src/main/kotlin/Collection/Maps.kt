fun main() {
    val mp  = hashMapOf<Int, Anime>(
        7 to Anime("One Peace", 1200),
        2 to Anime("Demon Slayer", 50),
        3 to Anime("Black Clove", 153)
    )

    println(mp.toSortedMap())

    println(mp.values.sortedBy { it.Ep })
    mp.put(5, Anime("HSDXD", 60))
    println(mp.count { it.key %2  == 1  })
    println(mp.values.groupBy { it.name })
  /*  println(mp.getOrDefault(100, null))

    for((k, v) in mp) {
        val (name, author) = v
        println("$k -> $name : $author")
    }
    for(i in 1..5)
        println(mp[i])


    val set = setOf<String>()*/
   //  getEpisode(*mp.keys.toIntArray())
}

fun getName(map: Map<Int, Anime>) {
    for((k, v) in map) {
        val (name, author) = v
        println("$k -> $name : $author")
    }



}

fun getEpisode(vararg Str: Int){
    for (str in Str ){
        println(str)
    }

}
/*

class Anime(val name: String, val Ep: Int) {
    operator fun component1() = name
    operator fun component2() = Ep
}
*/

data class Anime(val name: String, val Ep: Int)
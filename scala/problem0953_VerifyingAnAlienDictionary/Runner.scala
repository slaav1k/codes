package problem0953_VerifyingAnAlienDictionary

object Runner {
  def main(array: Array[String]): Unit = {
    println(Solution.isAlienSorted(Array[String]("hello", "leetcode"), "hlabcdefgijkmnopqrstuvwxyz"))
    println(Solution.isAlienSorted(Array[String]("word", "world", "row"), "worldabcefghijkmnpqstuvxyz"))
    println(Solution.isAlienSorted(Array[String]("apple", "app"), "abcdefghijklmnopqrstuvwxyz"))

  }

}

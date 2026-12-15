package problem0953_VerifyingAnAlienDictionary

object Solution {
  def isAlienSorted(words: Array[String], order: String): Boolean = {
    val rank = new Array[Int](26)
    var i = 0
    while (i < 26) {
      rank(order.charAt(i) - 'a') = i
      i += 1
    }
    
    var idx = 0
    while (idx < words.length - 1) {
      if (!inOrder(words(idx), words(idx + 1), rank)) {
        return false
      }
        idx += 1
    }
    true
  }

  private def inOrder(word1: String, word2: String, arr: Array[Int]): Boolean = {
    val minLen = math.min(word1.length, word2.length)
    var j = 0
    while (j < minLen) {
      val c1 = word1.charAt(j)
      val c2 = word2.charAt(j)
      if (c1 != c2) {
        return arr(c1 - 'a') < arr(c2 - 'a')
      }
      j += 1
    }
    word1.length <= word2.length
  }
}
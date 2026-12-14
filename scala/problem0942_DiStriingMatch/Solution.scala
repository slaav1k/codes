package problem0942_DiStriingMatch

object Solution {
  def diStringMatch(pStr: String): Array[Int] = {
    val n = pStr.length
    val res = new Array[Int](n + 1)
    var lo = 0
    var hi = n
    var i = 0
    while (i < n) {
      if (pStr.charAt(i) == 'I') {
        res(i) = lo
        lo += 1
      } else {
        res(i) = hi
        hi -= 1
      }
      i += 1
    }
    res(n) = lo
    res
  }
}

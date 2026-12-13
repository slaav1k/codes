package problem1844_ReplacAllDigitsWithCharacters

object Solution {
  def replaceDigits(pStr: String): String = {
    val chars = pStr.toCharArray
    var i = 1
    while (i < chars.length) {
      chars(i) = shift(chars(i - 1), chars(i) - '0')
      i += 2
    }
    new String(chars)
  }

  private def shift(pChar: Char, pOffset: Int): Char =
    (pChar + pOffset).toChar
}

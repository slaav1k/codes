package problem0942_DiStriingMatch

object Runner {
  def main(array: Array[String]): Unit = {
    println(Solution.diStringMatch("IDID").mkString("Array(", ", ", ")"))
    println(Solution.diStringMatch("III").mkString("Array(", ", ", ")"))
    println(Solution.diStringMatch("DDI").mkString("Array(", ", ", ")"))
  }

}

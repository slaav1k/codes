package problem0933_NumberOrRecentCalls

object Runner {
  def main(array: Array[String]): Unit = {
    val cnt = new RecentCounter()
    println(cnt.ping(1))
    println(cnt.ping(100))
    println(cnt.ping(3001))
    println(cnt.ping(3002))
  }

}

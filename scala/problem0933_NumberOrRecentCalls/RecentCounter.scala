package problem0933_NumberOrRecentCalls

import scala.collection.mutable

class RecentCounter() {
  private val queue = mutable.ArrayDeque.empty[Int]

  def ping(t: Int): Int = {
    queue.append(t)
    val minTime = t - 3000
    while (queue.nonEmpty && queue.head < minTime) {
      queue.removeHead()
    }
    queue.size
  }
}

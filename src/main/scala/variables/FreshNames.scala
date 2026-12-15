package variables

import scala.annotation.tailrec

object FreshNames:

  def freshName(base: String, avoid: Set[String]): String =
    @tailrec
    def loop(candidate: String): String =
      if !avoid.contains(candidate) then candidate
      else loop(candidate + "'")

    loop(base + "'")

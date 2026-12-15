package evaluation

object Processing:

  def line(maxSteps: Int, input: String): String =
    "interactive placeholder"

  def batch(maxSteps: Int, input: String): String =
    input.linesIterator.map(text => line(maxSteps, text) + "\n").mkString

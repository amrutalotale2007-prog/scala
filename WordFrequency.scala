import scala.io.Source

object WordFrequency {
  def main(args: Array[String]): Unit = {
    val file = Source.fromFile("Amruta.txt")
    val text = file.getLines().mkString(" ").toLowerCase
    file.close()

    val words = text.split("\\W+").filter(_.nonEmpty)
    val frequency = words.groupBy(identity).mapValues(_.length)

    frequency.toSeq.sortBy(_._1).foreach {
      case (word, count) =>
        println(s"$word -> $count")
    }
  }
}
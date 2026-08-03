import scala.io.Source

object SortDataset {

  def main(args: Array[String]): Unit = {


    val filePath = "SBIN.NS.csv"

    val lines = Source.fromFile(filePath).getLines().toList

    val header = lines.head

    val data = lines.tail


    val sortedData = data.flatMap { line =>
      val cols = line.split(",")

      if (cols.length > 4) {
        try {
          val close = cols(4).trim
          if (close.equalsIgnoreCase("null") || close.isEmpty)
            None
          else
            Some((close.toDouble, line))
        } catch {
          case _: Exception => None
        }
      } else {
        None
      }
    }.sortBy(-_._1)

    println("Top 5 Rows Sorted by Close Price (Descending)")
    println("------------------------------------------------")
    println(header)

    sortedData.take(5).foreach { row =>
      println(row._2)
    }
  }
}
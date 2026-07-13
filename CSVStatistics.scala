import com.github.tototoshi.csv._
import java.io.File

object CSVStatistics {

  def main(args: Array[String]): Unit = {

    // Read CSV file
    val reader = CSVReader.open(
      new File("apple_products_pricing_2020_2026.csv/apple_products_pricing_2020_2026.csv")
    )

    val rows = reader.all()
    reader.close()

    val headers = rows.head
    val data = rows.tail

    println("========== BASIC STATISTICS ==========\n")

    for (i <- headers.indices) {

      // Collect numeric values from the current column
      val values = data.flatMap { row =>
        try {
          Some(row(i).trim.toDouble)
        } catch {
          case _: Exception => None
        }
      }

      if (values.nonEmpty) {

        val count = values.length
        val sum = values.sum
        val mean = sum / count
        val min = values.min
        val max = values.max

        println(s"Column : ${headers(i)}")
        println(s"Count  : $count")
        println(s"Sum    : $sum")
        println(s"Mean   : $mean")
        println(s"Min    : $min")
        println(s"Max    : $max")
        println("--------------------------------------")
      }
    }
  }
}
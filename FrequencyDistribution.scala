import scala.io.Source

object FrequencyDistribution {

  def main(args: Array[String]): Unit = {

    // Change the path if your CSV is in another location
    val filePath = "SBIN.NS.csv"

    // Read CSV file (skip header)
    val lines = Source.fromFile(filePath).getLines().drop(1)

    // Read Close column and ignore null/invalid values
    val closePrices = lines.flatMap { line =>
      val cols = line.split(",")

      if (cols.length > 4) {
        try {
          val value = cols(4).trim
          if (value.equalsIgnoreCase("null") || value.isEmpty)
            None
          else
            Some(value.toDouble)
        } catch {
          case _: Exception => None
        }
      } else {
        None
      }
    }.toList

    if (closePrices.isEmpty) {
      println("No valid numeric data found.")
      return
    }

    val minValue = closePrices.min
    val maxValue = closePrices.max

    val numberOfClasses = 10
    val classWidth = math.ceil((maxValue - minValue) / numberOfClasses).toInt.max(1)

    println("\nFrequency Distribution and Cumulative Frequency")
    println("------------------------------------------------------------")
    println(f"${"Class Interval"}%-20s${"Frequency"}%-12s${"Cumulative"}")

    var lower = minValue.toInt
    var cumulative = 0

    while (lower <= maxValue) {

      val upper = lower + classWidth

      val frequency = closePrices.count { value =>
        if (upper > maxValue)
          value >= lower && value <= upper
        else
          value >= lower && value < upper
      }

      cumulative += frequency

      println(f"$lower%-8d - $upper%-8d $frequency%-12d$cumulative")

      lower = upper
    }

    Source.fromFile(filePath).close()
  }
}
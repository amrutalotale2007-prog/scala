import scala.io.Source

object MovingAverage {

  def main(args: Array[String]): Unit = {

    val data = Source.fromFile("SBIN.NS.csv")
      .getLines()
      .drop(1)
      .flatMap { line =>
        val values = line.split(",")

        if (values.length >= 5)
          scala.util.Try(values(4).toDouble).toOption
        else
          None
      }
      .toVector

    val window = 20

    val sma = data.sliding(window)
      .map(values => values.sum / values.size)
      .toVector

    val weights = (1 to window).map(_.toDouble).toVector

    val wma = data.sliding(window)
      .map { values =>
        values.zip(weights)
          .map { case (value, weight) =>
            value * weight
          }
          .sum / weights.sum
      }
      .toVector

    val alpha = 0.3

    val ema = data.drop(1).scanLeft(data.head) {
      case (previous, current) =>
        alpha * current + (1 - alpha) * previous
    }

    println("Dataset: SBIN.NS.csv")
    println("Feature Used: Close Price")
    println("Total Records: " + data.length)

    println("\nFirst 10 Close Prices:")
    println(data.take(10))

    println("\nFirst 10 SMA Values:")
    println(sma.take(10))

    println("\nFirst 10 WMA Values:")
    println(wma.take(10))

    println("\nFirst 10 EMA Values:")
    println(ema.take(10))
  }
}
import scala.io.Source
import scala.math.sqrt

object PearsonCorrelation {

  def main(args: Array[String]): Unit = {

    val file = "college_sleep_and_gpa.csv"

    val lines = Source.fromFile(file).getLines().toList

    val header = lines.head.split(",", -1)

    val sleepIndex = header.indexOf("avg_sleep_hours")
    val gpaIndex = header.indexOf("term_gpa")

    val data = lines.tail.flatMap { line =>
      val values = line.split(",", -1)

      try {
        val sleep = values(sleepIndex).toDouble
        val gpa = values(gpaIndex).toDouble

        if (!sleep.isNaN && !gpa.isNaN)
          Some((sleep, gpa))
        else
          None

      } catch {
        case _: Exception => None
      }
    }

    val x = data.map(_._1)
    val y = data.map(_._2)

    val n = x.length

    val meanX = x.sum / n
    val meanY = y.sum / n

    val numerator =
      x.zip(y).map {
        case (xi, yi) =>
          (xi - meanX) * (yi - meanY)
      }.sum

    val denominator =
      sqrt(
        x.map(xi => math.pow(xi - meanX, 2)).sum *
          y.map(yi => math.pow(yi - meanY, 2)).sum
      )

    val r = numerator / denominator

    println("Number of observations: " + n)
    println(f"Pearson Correlation Coefficient (r): $r%.4f")

    if (r > 0)
      println("Interpretation: Positive relationship")
    else if (r < 0)
      println("Interpretation: Negative relationship")
    else
      println("Interpretation: No linear relationship")

    val t =
      r * sqrt((n - 2).toDouble / (1 - r * r))

    val degreesOfFreedom = n - 2

    println(f"t-statistic: $t%.4f")
    println("Degrees of freedom: " + degreesOfFreedom)
    println("Significance Level: 0.05")
    println("Critical t-value: ±1.96")

    if (math.abs(t) > 1.96) {
      println("Result: Significant correlation")
      println("Reject H0")
    } else {
      println("Result: Not significant correlation")
      println("Fail to reject H0")
    }
  }
}
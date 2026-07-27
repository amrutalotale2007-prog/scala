import scala.io.Source

object PearsonCorrelation {

  def main(args: Array[String]): Unit = {

    val fileName = "social_media_addiction_mental_wellbeing.csv"

    val lines = Source.fromFile(fileName).getLines().toList

    val header = lines.head.split(",").map(_.trim)

    val data = lines.tail.map { line =>
      line.split(",").map(_.trim)
    }

    val usageIndex = header.indexOf("Daily_Usage_Hours")
    val wellbeingIndex = header.indexOf("Mental_Wellbeing_Score")

    if (usageIndex == -1 || wellbeingIndex == -1) {
      println("Required columns not found.")
      println("Available columns:")
      header.foreach(println)
      return
    }

    val values = data.flatMap { row =>
      try {
        Some(
          (
            row(usageIndex).toDouble,
            row(wellbeingIndex).toDouble
          )
        )
      } catch {
        case _: Exception => None
      }
    }

    val x = values.map(_._1)
    val y = values.map(_._2)

    val n = x.length

    val meanX = x.sum / n
    val meanY = y.sum / n

    val numerator =
      x.zip(y)
        .map {
          case (xi, yi) =>
            (xi - meanX) * (yi - meanY)
        }
        .sum

    val denominatorX =
      x.map(xi => math.pow(xi - meanX, 2)).sum

    val denominatorY =
      y.map(yi => math.pow(yi - meanY, 2)).sum

    val r =
      numerator / math.sqrt(denominatorX * denominatorY)

    println("====================================")
    println("      PEARSON CORRELATION ANALYSIS")
    println("====================================")

    println(s"Number of observations: $n")
    println(f"Mean Daily Usage Hours: $meanX%.3f")
    println(f"Mean Mental Wellbeing Score: $meanY%.3f")
    println(f"Pearson Correlation (r): $r%.4f")

    if (r > 0) {
      println("Relationship: POSITIVE")
    } else if (r < 0) {
      println("Relationship: NEGATIVE")
    } else {
      println("Relationship: NO LINEAR RELATIONSHIP")
    }

    val strength =
      math.abs(r) match {
        case value if value < 0.2 => "Very Weak"
        case value if value < 0.4 => "Weak"
        case value if value < 0.6 => "Moderate"
        case value if value < 0.8 => "Strong"
        case _ => "Very Strong"
      }

    println(s"Strength of Relationship: $strength")

    val tValue =
      r * math.sqrt((n - 2).toDouble / (1 - r * r))

    val degreesOfFreedom = n - 2
    val criticalT = 1.96

    println()
    println("====================================")
    println("          SIGNIFICANCE TEST")
    println("====================================")

    println(f"t-value: $tValue%.4f")
    println(s"Degrees of Freedom: $degreesOfFreedom")
    println(f"Critical t-value: $criticalT%.2f")

    if (math.abs(tValue) > criticalT) {

      println("Result: SIGNIFICANT")
      println(
        "The correlation is statistically significant at the 5% significance level."
      )
      println(
        "There is a significant relationship between social media usage and mental wellbeing."
      )

    } else {

      println("Result: NOT SIGNIFICANT")
      println(
        "The correlation is not statistically significant at the 5% significance level."
      )
    }

    Source.fromFile(fileName).close()
  }
}
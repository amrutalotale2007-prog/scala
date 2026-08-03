import breeze.linalg._
import breeze.stats.mean

object LinearRegressionExample {

  def main(args: Array[String]): Unit = {

    val x = DenseVector(2.0, 4.0, 6.0, 8.0, 10.0)
    val y = DenseVector(5.0, 9.0, 13.0, 17.0, 21.0)

    println("Original Data")
    println(s"x = $x")
    println(s"y = $y")

    val meanX = mean(x)
    val meanY = mean(y)

    val numerator = (x - meanX).dot(y - meanY)
    val denominator = (x - meanX).dot(x - meanX)

    val slope = numerator / denominator
    val intercept = meanY - slope * meanX

    println("\nLinear Regression Model")
    println(s"Intercept = $intercept")
    println(s"Slope = $slope")

    println(s"\nEquation:")
    println(s"y = $intercept + $slope * x")

    val newX = 12.0
    val predictedY = intercept + slope * newX

    println(s"\nPrediction")
    println(s"x = $newX")
    println(s"Predicted y = $predictedY")
  }
}
import breeze.linalg._
import breeze.numerics.sigmoid
import scala.io.Source

object LogisticRegressionExample {

  def main(args: Array[String]): Unit = {

    val fileName = "logistic_dataset.csv"

    val lines = Source.fromFile(fileName).getLines().drop(1).toArray

    val features = lines.map { line =>
      val cols = line.split(",")
      DenseVector(cols(0).toDouble, cols(1).toDouble)
    }

    val labels = lines.map { line =>
      val cols = line.split(",")
      cols(2).toDouble
    }

    val X = DenseMatrix(features: _*)
    val y = DenseVector(labels)

    println("Dataset Loaded Successfully")
    println(s"Rows = ${X.rows}")
    println(s"Columns = ${X.cols}")

    println("\nClassification Results")

    for (i <- 0 until X.rows) {

      val score = X(i, 0) + X(i, 1) - 6.0

      val probability = sigmoid(score)

      val predicted =
        if (probability >= 0.5) 1
        else 0

      println(
        s"Record ${i + 1}: Actual = ${y(i).toInt}, Predicted = $predicted, Probability = ${"%.4f".format(probability)}"
      )
    }

    val newPoint = DenseVector(5.2, 5.0)

    val newScore = newPoint(0) + newPoint(1) - 6.0

    val newProbability = sigmoid(newScore)

    val newClass =
      if (newProbability >= 0.5) 1
      else 0

    println("\nPrediction for New Data")

    println(s"Feature1 = ${newPoint(0)}")
    println(s"Feature2 = ${newPoint(1)}")
    println(s"Probability = ${"%.4f".format(newProbability)}")
    println(s"Predicted Class = $newClass")
  }
}
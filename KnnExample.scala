import breeze.linalg.{DenseVector, euclideanDistance}
import scala.io.Source

object KnnExample {

  case class DataPoint(features: DenseVector[Double], label: String)

  def main(args: Array[String]): Unit = {

    val file = "cjs.csv"

    val lines = Source.fromFile(file).getLines().toSeq
    val header = lines.head.split(",", -1)

    val data = lines.tail.flatMap { line =>
      val values = line.split(",", -1)

      try {
        val label = values(1)
        val tl = values(4).toDouble
        val in = values(5).toDouble
        val internode1 = values(6).toDouble

        Some(
          DataPoint(
            DenseVector(tl, in.toDouble, internode1),
            label
          )
        )
      } catch {
        case _: Exception => None
      }
    }

    println("Number of valid data points: " + data.length)

    println("\nFirst 10 training data points:")
    data.take(10).foreach { p =>
      println(s"Features: ${p.features}, Label: ${p.label}")
    }

    val newPointFeatures = DenseVector(
      data.head.features(0),
      data.head.features(1),
      data.head.features(2)
    )

    println("\nNew data point to classify:")
    println(newPointFeatures)

    var minDistance = Double.MaxValue
    var predictedLabel = ""

    for (point <- data) {

      val dist = euclideanDistance(
        newPointFeatures,
        point.features
      )

      if (dist < minDistance) {
        minDistance = dist
        predictedLabel = point.label
      }
    }

    println("\nClassification Result:")
    println("Nearest neighbor distance: " + minDistance)
    println("Predicted label: " + predictedLabel)
  }
}
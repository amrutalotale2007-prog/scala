import breeze.linalg._
import breeze.stats.distributions.Rand
import scala.io.Source

object KMeansExample {

  def main(args: Array[String]): Unit = {

    val filePath = "cjs.csv"
    val k = 2
    val maxIterations = 100

    println("Reading dataset...")

    val lines = Source.fromFile(filePath).getLines().toList

    val rows = lines.tail.map(_.split(",", -1).map(_.trim))

    val numericColumns = Array(0, 4, 5, 6)

    val validRows = rows.filter { row =>
      numericColumns.forall { col =>
        row(col) != "?" &&
          row(col).nonEmpty &&
          row(col).toDoubleOption.isDefined
      }
    }

    val data = DenseMatrix.zeros[Double](
      validRows.length,
      numericColumns.length
    )

    for (i <- validRows.indices) {
      for (j <- numericColumns.indices) {
        data(i, j) =
          validRows(i)(numericColumns(j)).toDouble
      }
    }

    println("Dataset loaded successfully.")
    println(s"Total rows: ${rows.length}")
    println(s"Valid rows used: ${data.rows}")
    println(s"Number of features: ${data.cols}")

    val numFeatures = data.cols

    var centroids =
      DenseMatrix.zeros[Double](k, numFeatures)

    val randomIndices =
      (0 until data.rows)
        .toList
        .sortBy(_ => Rand.uniform.get)
        .take(k)

    for (i <- 0 until k) {
      for (j <- 0 until numFeatures) {
        centroids(i, j) =
          data(randomIndices(i), j)
      }
    }

    println("\nInitial Centroids:")
    println(centroids)

    var assignments =
      DenseVector.zeros[Int](data.rows)

    var previousAssignments =
      DenseVector.fill[Int](data.rows)(-1)

    var iteration = 0
    var converged = false

    while (iteration < maxIterations && !converged) {

      println(s"\n--- Iteration ${iteration + 1} ---")

      for (i <- 0 until data.rows) {

        val point =
          DenseVector(
            (0 until numFeatures)
              .map(j => data(i, j))
              .toArray
          )

        var minDistance = Double.MaxValue
        var closestCentroid = -1

        for (j <- 0 until k) {

          val centroid =
            DenseVector(
              (0 until numFeatures)
                .map(x => centroids(j, x))
                .toArray
            )

          val distance =
            euclideanDistance(point, centroid)

          if (distance < minDistance) {
            minDistance = distance
            closestCentroid = j
          }
        }

        assignments(i) = closestCentroid
      }

      if (assignments == previousAssignments) {
        converged = true
      } else {
        previousAssignments =
          assignments.copy
      }

      val newCentroids =
        DenseMatrix.zeros[Double](k, numFeatures)

      val clusterCounts =
        DenseVector.zeros[Int](k)

      for (i <- 0 until data.rows) {

        val clusterId =
          assignments(i)

        for (j <- 0 until numFeatures) {
          newCentroids(clusterId, j) +=
            data(i, j)
        }

        clusterCounts(clusterId) += 1
      }

      for (i <- 0 until k) {

        if (clusterCounts(i) > 0) {

          for (j <- 0 until numFeatures) {
            newCentroids(i, j) =
              newCentroids(i, j) /
                clusterCounts(i).toDouble
          }
        }
      }

      centroids = newCentroids

      println("Updated Centroids:")
      println(centroids)

      iteration += 1
    }

    println("\n--- Final Results ---")

    println(
      s"K-means algorithm converged in $iteration iterations."
    )

    println("\nFinal Centroids:")
    println(centroids)

    println("\nCluster Counts:")

    for (i <- 0 until k) {

      val count =
        (0 until data.rows)
          .count(j => assignments(j) == i)

      println(
        s"Cluster $i = $count data points"
      )
    }

    println("\nFinal Cluster Assignments:")

    for (i <- 0 until data.rows) {
      println(
        s"Data Point ${i + 1} -> Cluster ${assignments(i)}"
      )
    }
  }
}
import breeze.linalg._

object practical4 {

  def main(args: Array[String]): Unit = {

    // Create a sparse vector of size 5
    val sparseVec = SparseVector.zeros[Double](5)
    sparseVec(1) = 2.0
    sparseVec(3) = 4.0
    sparseVec(4) = 5.0

    println("Sparse Vector:")
    println(sparseVec)

    // Convert sparse vector to dense vector
    val denseVec = sparseVec.toDenseVector

    println("\nDense Vector:")
    println(denseVec)

    // Calculate sum
    val sum = breeze.linalg.sum(denseVec)

    // Calculate mean
    val mean = sum / denseVec.length

    // Create another dense vector
    val v2 = DenseVector(1.0, 2.0, 3.0, 4.0, 5.0)

    // Calculate dot product
    val dotProduct = denseVec dot v2

    println("\nSum = " + sum)
    println("Mean = " + mean)
    println("Dot Product = " + dotProduct)
  }
}
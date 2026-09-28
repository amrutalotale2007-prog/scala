import org.apache.spark.sql.SparkSession
import org.apache.spark.sql.functions._

object PolynomialFeatures {

  def main(args: Array[String]): Unit = {

    val spark = SparkSession.builder()
      .appName("Polynomial Features")
      .master("local[*]")
      .getOrCreate()

    spark.sparkContext.setLogLevel("ERROR")

    import spark.implicits._

    println("======================================")
    println("        POLYNOMIAL FEATURES")
    println("======================================")

    val filePath = "Sales_transactions_2022_2025.csv"

    val fileExists = new java.io.File(filePath).exists()

    val salesData = if (fileExists) {

      println("\nGiven Dataset Found")
      println("Reading CSV file...")

      val df = spark.read
        .option("header", "true")
        .option("inferSchema", "true")
        .csv(filePath)

      println("\nOriginal Dataset:")
      df.show(5, false)

      df
        .withColumn(
          "Sales",
          col("Sales_Amount").cast("double")
        )
        .filter(col("Sales").isNotNull)

    } else {

      println("\nCSV file not found.")
      println("Using synthetic sales data...")

      val data = Seq(
        1200.0,
        1350.0,
        1100.0,
        1500.0,
        1750.0,
        1600.0,
        1800.0,
        1450.0,
        1550.0,
        1900.0
      )

      data.toDF("Sales")
    }

    println("\n======================================")
    println("          SALES VALUES")
    println("======================================")

    salesData
      .select("Sales")
      .show(10, false)

    val polynomialFeatures = salesData
      .select(
        col("Sales"),
        pow(col("Sales"), 2).alias("Sales_Power_2"),
        pow(col("Sales"), 3).alias("Sales_Power_3")
      )

    println("\n======================================")
    println("       POLYNOMIAL FEATURES")
    println("======================================")

    polynomialFeatures.show(10, false)

    println("\n======================================")
    println("      DEGREE 3 POLYNOMIAL")
    println("======================================")

    polynomialFeatures.printSchema()

    println("\nPolynomial features generated successfully.")

    println("\n======================================")
    println("       PROGRAM COMPLETED")
    println("======================================")

    spark.stop()
  }
}
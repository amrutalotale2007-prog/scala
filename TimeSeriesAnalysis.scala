import org.apache.spark.sql.SparkSession
import org.apache.spark.sql.functions._
import org.apache.spark.sql.expressions.Window

object TimeSeriesAnalysis {

  def main(args: Array[String]): Unit = {

    val spark = SparkSession.builder()
      .appName("Basic Time Series Analysis")
      .master("local[*]")
      .getOrCreate()

    spark.sparkContext.setLogLevel("ERROR")

    import spark.implicits._

    println("======================================")
    println("     BASIC TIME SERIES ANALYSIS")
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
        .withColumn("Date", to_date(col("Order_Date")))
        .withColumn(
          "Sales",
          col("Sales_Amount").cast("double")
        )

    } else {

      println("\nCSV file not found.")
      println("Generating synthetic daily sales data for one month...")

      val data = Seq(
        ("2025-01-01", 1200.0),
        ("2025-01-02", 1350.0),
        ("2025-01-03", 1100.0),
        ("2025-01-04", 1500.0),
        ("2025-01-05", 1750.0),
        ("2025-01-06", 1600.0),
        ("2025-01-07", 1800.0),
        ("2025-01-08", 1450.0),
        ("2025-01-09", 1550.0),
        ("2025-01-10", 1900.0),
        ("2025-01-11", 2100.0),
        ("2025-01-12", 1950.0),
        ("2025-01-13", 1700.0),
        ("2025-01-14", 1850.0),
        ("2025-01-15", 2200.0),
        ("2025-01-16", 2050.0),
        ("2025-01-17", 2300.0),
        ("2025-01-18", 2150.0),
        ("2025-01-19", 2000.0),
        ("2025-01-20", 2400.0),
        ("2025-01-21", 2250.0),
        ("2025-01-22", 2500.0),
        ("2025-01-23", 2350.0),
        ("2025-01-24", 2600.0),
        ("2025-01-25", 2800.0),
        ("2025-01-26", 2700.0),
        ("2025-01-27", 2900.0),
        ("2025-01-28", 2750.0),
        ("2025-01-29", 3000.0),
        ("2025-01-30", 3200.0)
      )

      data.toDF("Date", "Sales")
        .withColumn("Date", to_date(col("Date")))
    }

    println("\n======================================")
    println("           DAILY SALES")
    println("======================================")

    val dailySales = salesData
      .filter(col("Date").isNotNull)
      .filter(col("Sales").isNotNull)
      .groupBy("Date")
      .agg(
        round(sum("Sales"), 2).alias("Daily_Sales")
      )
      .orderBy("Date")

    dailySales.show(31, false)

    val windowSpec = Window
      .orderBy("Date")
      .rowsBetween(-6, 0)

    val timeSeries = dailySales
      .withColumn(
        "Moving_Average_7_Days",
        round(
          avg(col("Daily_Sales")).over(windowSpec),
          2
        )
      )
      .orderBy("Date")

    println("\n======================================")
    println("       TIME SERIES ANALYSIS")
    println("======================================")

    timeSeries.show(31, false)

    println("\n======================================")
    println("             SUMMARY")
    println("======================================")

    val summary = dailySales.agg(
      round(sum("Daily_Sales"), 2).alias("Total_Sales"),
      round(avg("Daily_Sales"), 2).alias("Average_Sales"),
      round(max("Daily_Sales"), 2).alias("Highest_Sales"),
      round(min("Daily_Sales"), 2).alias("Lowest_Sales")
    )

    summary.show(false)

    println("\n======================================")
    println("       PROGRAM COMPLETED")
    println("======================================")

    spark.stop()
  }
}
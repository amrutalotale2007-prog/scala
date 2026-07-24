import breeze.plot._
import breeze.linalg._
import scala.io.Source

object Histogram {

  def main(args: Array[String]): Unit = {


    val file = "social_media_addiction_mental_wellbeing.csv"

    val lines = Source.fromFile(file).getLines().toList

    val data = lines.tail.flatMap { line =>
      val columns = line.split(",", -1)

      try {

        Some(columns(6).trim.toDouble)
      } catch {
        case _: Exception => None
      }
    }


    val usageHours = DenseVector(data.toArray)


    val figure = Figure("Histogram of Daily Social Media Usage")

    val plot = figure.subplot(0)

    plot += hist(
      usageHours,
      10
    )

    plot.xlabel = "Daily Usage Hours"
    plot.ylabel = "Frequency"


    plot.title = "Distribution of Daily Social Media Usage"

    figure.refresh()
  }
}
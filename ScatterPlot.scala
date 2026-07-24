import breeze.plot._
import breeze.linalg._
import scala.io.Source
import java.awt.Color

object ScatterPlot {

  def main(args: Array[String]): Unit = {

    val file = "social_media_addiction_mental_wellbeing.csv"

    val lines = Source.fromFile(file).getLines().toList

    val data = lines.tail.flatMap { line =>
      val columns = line.split(",", -1)

      try {
        val usage = columns(6).trim.toDouble
        val wellbeing = columns(28).trim.toDouble
        Some((usage, wellbeing))
      } catch {
        case _: Exception => None
      }
    }

    val lowUsage = data.filter(_._1 < 4).take(15)

    val mediumUsage =
      data.filter(x => x._1 >= 4 && x._1 < 8).take(15)

    val highUsage =
      data.filter(_._1 >= 8).take(15)
    // Low Usage - Blue
    val x1 = DenseVector(lowUsage.map(_._1).toArray)
    val y1 = DenseVector(lowUsage.map(_._2).toArray)

    // Medium Usage - Green
    val x2 = DenseVector(mediumUsage.map(_._1).toArray)
    val y2 = DenseVector(mediumUsage.map(_._2).toArray)

    // High Usage - Red
    val x3 = DenseVector(highUsage.map(_._1).toArray)
    val y3 = DenseVector(highUsage.map(_._2).toArray)

    val figure = Figure("Daily Social Media Usage vs Mental Wellbeing")
    val plot = figure.subplot(0)

    plot += scatter(
      x1, y1,
      (i: Int) => 0.05,
      (i: Int) => Color.BLUE
    )

    plot += scatter(
      x2, y2,
      (i: Int) => 0.05,
      (i: Int) => Color.GREEN
    )

    plot += scatter(
      x3, y3,
      (i: Int) => 0.05,
      (i: Int) => Color.RED
    )

    plot.xlabel = "Daily Usage Hours"
    plot.ylabel = "Mental Wellbeing Score"
    plot.title = "Daily Social Media Usage vs Mental Wellbeing"

    figure.refresh()
  }
}
import breeze.plot._
import breeze.linalg._
import scala.io.Source
import java.awt.Color

object CombinedPlot {

  def main(args: Array[String]): Unit = {

    val data = Source
      .fromFile("social_media_addiction_mental_wellbeing.csv")
      .getLines()
      .toList
      .tail
      .flatMap { line =>
        val columns = line.split(",", -1)
        try {
          val usage = columns(6).trim.toDouble
          val wellbeing = columns(28).trim.toDouble
          Some((usage, wellbeing))
        } catch {
          case _: Exception => None
        }
      }
      .take(20)
      .sortBy(_._1)

    val xValues = data.map(_._1).toArray
    val yValues = data.map(_._2).toArray

    val x = DenseVector(xValues)
    val y = DenseVector(yValues)

    val figure = Figure("Daily Usage vs Mental Wellbeing")
    val chart = figure.subplot(0)

    chart += breeze.plot.plot(x, y, style = '-', colorcode = "blue")

    chart += scatter(
      x,
      y,
      (i: Int) => 0.08,
      (i: Int) => Color.RED,
      (i: Int) => "",
      (i: Int) => "",
      "Data Points"
    )

    chart.xlabel = "Daily Usage Hours"
    chart.ylabel = "Mental Wellbeing Score"
    chart.title = "Daily Social Media Usage vs Mental Wellbeing"

    figure.refresh()
  }
}
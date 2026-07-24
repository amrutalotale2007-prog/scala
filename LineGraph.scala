import breeze.plot._
import breeze.linalg._
import scala.io.Source

object LineGraph {

  def main(args: Array[String]): Unit = {

    val data = Source
      .fromFile("social_media_addiction_mental_wellbeing.csv")
      .getLines()
      .toList
      .tail
      .take(20)
      .map(_.split(",")(28).toDouble)

    val x = DenseVector((1 to 20).map(_.toDouble).toArray)
    val y = DenseVector(data.toArray)

    val figure = Figure("Mental Wellbeing Trend")
    val chart = figure.subplot(0)

    chart += breeze.plot.plot(x, y)

    chart.xlabel = "Record Number"
    chart.ylabel = "Mental Wellbeing Score"
    chart.title = "Mental Wellbeing Score Trend"

    figure.refresh()
  }
}
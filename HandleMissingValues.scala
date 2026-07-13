import com.github.tototoshi.csv._
import java.io.File

object HandleMissingValues {

  def main(args: Array[String]): Unit = {

    // Read the CSV file
    val reader = CSVReader.open(
      new File("music_streaming_habits_2026.csv/music_streaming_habits_2026.csv")
    )

    val rows = reader.all()
    reader.close()

    val headers = rows.head
    val data = rows.tail

    // Calculate mean for each numeric column
    val means = headers.indices.map { i =>
      val values = data.flatMap { row =>
        if (row(i).trim.isEmpty) None
        else {
          try {
            Some(row(i).toDouble)
          } catch {
            case _: Exception => None
          }
        }
      }

      if (values.nonEmpty) values.sum / values.size
      else Double.NaN
    }

    // Replace missing values with column mean
    val updatedData = data.map { row =>
      row.indices.map { i =>
        if (row(i).trim.isEmpty && !means(i).isNaN)
          means(i).formatted("%.2f")
        else
          row(i)
      }
    }

    // Write updated data to a new CSV file
    val writer = CSVWriter.open(new File("music_streaming_habits_2026_updated.csv"))

    writer.writeRow(headers)
    updatedData.foreach(writer.writeRow)

    writer.close()

    println("Missing values replaced successfully!")
    println("Output file: music_streaming_habits_2026_updated.csv")
  }
}
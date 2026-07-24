import com.github.tototoshi.csv._
import java.io.File

object OneHotEncoding {
  def main(args: Array[String]): Unit = {

    val reader = CSVReader.open(new File("Bank_Marketing_Dataset.csv"))
    val data = reader.allWithHeaders()
    reader.close()

    val categories = data.map(_("V2")).distinct.sorted

    val newData = data.map { row =>
      val value = row("V2")

      val oneHot = categories.map { category =>
        "V2_" + category -> (if (category == value) "1" else "0")
      }.toMap

      (row - "V2") ++ oneHot
    }

    val headers = newData.head.keys.toList

    println(headers.mkString(","))

    newData.take(10).foreach { row =>
      println(headers.map(row).mkString(","))
    }
  }
}
import com.github.tototoshi.csv._
import java.io.File

object FilterPokemon {

  def main(args: Array[String]): Unit = {


    val file = new File("PokemonData.csv")
    
    if (!file.exists()) {
      println("Error: PokemonData.csv not found!")
      println("Place PokemonData.csv in the project folder (same folder as build.sbt).")
      return
    }


    val reader = CSVReader.open(file)
    val rows = reader.all()
    reader.close()

    val headers = rows.head
    val data = rows.tail


    val attackIndex = headers.indexOf("Attack")

    if (attackIndex == -1) {
      println("Error: 'Attack' column not found in CSV.")
      return
    }


    val threshold = 100


    val filteredRows = data.filter { row =>
      try {
        row(attackIndex).toDouble > threshold
      } catch {
        case _: Exception => false
      }
    }


    println("===============================================")
    println(s"Pokemon with Attack > $threshold")
    println("===============================================")

    println(headers.mkString("\t"))

    filteredRows.foreach { row =>
      println(row.mkString("\t"))
    }


    val writer = CSVWriter.open(new File("FilteredPokemon.csv"))

    writer.writeRow(headers)

    filteredRows.foreach { row =>
      writer.writeRow(row)
    }

    writer.close()

    println()
    println("Filtered data saved successfully!")
    println("Output File: FilteredPokemon.csv")
  }
}
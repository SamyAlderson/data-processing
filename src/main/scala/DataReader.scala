// DataReader.scala
// 2026
// This class reads data from a variety of sources

import java.util.Properties
import java.io.FileInputStream
import java.util.Scanner

import scala.io.Source

class DataReader {

  // Load properties from config file
  def loadConfig: Properties = {
    val properties = new Properties()
    val file = new FileInputStream("src/main/resources/config.properties")
    properties.load(file)
    file.close()
    properties
  }

  // Read data from a file
  def readFile(filename: String): Array[String] = {
    println(s"Reading from $filename...")
    Source.fromFile(filename).getLines().toArray
  }

  // Read data from a URL
  def readUrl(url: String): Array[String] = {
    println(s"Reading from $url...")
    val scanner = new Scanner(new java.net.URL(url).openStream)
    val lines = new java.util.ArrayList[String]()
    while (scanner.hasNextLine) {
      lines.add(scanner.nextLine())
    }
    scanner.close()
    lines.toArray
  }

  // Read data from a database (using a simple JDBC connection)
  def readDb(username: String, password: String, url: String): Array[String] = {
    println(s"Reading from $url...")
    val props = new java.util.Properties()
    props.put("user", username)
    props.put("password", password)
    val conn = new java.sql.DriverManager.getConnection(url, props)
    val statement = conn.createStatement()
    val results = statement.executeQuery("SELECT * FROM data")
    val lines = new java.util.ArrayList[String]()
    while (results.next()) {
      lines.add(results.toString())
    }
    conn.close()
    lines.toArray
  }
}
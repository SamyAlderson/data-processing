// src/main/scala/Transformer.scala
// 2026

object Transformer {
  // Basic configuration file for transformer settings
  val configPath = "src/main/resources/config.properties"

  // Data transformer class
  def transform(data: Map[String, String]): Map[String, String] = {
    // Load configuration from file
    val config = loadConfig()

    // Apply transformations based on config
    val transformed = applyTransformations(data, config)

    // Validate transformed data
    val validated = validateData(transformed, config)

    validated
  }

  // Load configuration from file
  def loadConfig(): Map[String, String] = {
    val config = scala.io.Source.fromFile(configPath).getLines.toList
    // Simple config parser, just returns a map of key-value pairs
    config.map(_.split("=")).map{x => (x(0), x(1))}.toMap
  }

  // Apply transformations based on config
  def applyTransformations(data: Map[String, String], config: Map[String, String]): Map[String, String] = {
    // Simple transformation example, just lowercase all values
    data.map { case (key, value) => (key, value.toLowerCase) }
  }

  // Validate transformed data
  def validateData(data: Map[String, String], config: Map[String, String]): Map[String, String] = {
    // Validate based on config rules
    config.map { case (key, rule) =>
      if (rule.equals("required")) {
        if (data.contains(key)) {
          (key, data(key))
        } else {
          // Data is invalid, return an error message
          (key, "Missing value")
        }
      } else {
        (key, data(key))
      }
    }.toMap
  }

  // Test the transformer
  def main(args: Array[String]): Unit = {
    // Create some sample data
    val data = Map("name" -> "John", "age" -> "30")

    // Transform the data
    val transformed = transform(data)

    // Print the results
    println(transformed)
  }
}
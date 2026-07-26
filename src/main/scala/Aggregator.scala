// Aggregator.scala

object Aggregator {
  def aggregate(data: List[Map[String, Any]]): Map[String, Any] = {
    // simple aggregation, could be made more complex in future
    val result = data.foldLeft(Map.empty[String, Any]) {
      case (acc, item) =>
        item.foldLeft(acc) {
          case ((acc, (key, value)), _) =>
            acc + (key -> (acc.get(key).getOrElse(List.empty[Any]) :+ value))
        }
    }
    result
  }

  def aggregateDistinct(data: List[Map[String, Any]]) = {
    // basic distinct aggregation, can be improved with more complex logic
    val result = data.foldLeft(Map.empty[String, Any]) {
      case (acc, item) =>
        item.foldLeft(acc) {
          case ((acc, (key, value)), _) =>
            acc + (key -> value) // overwrite existing value
        }
    }
    result
  }

  def aggregateCount(data: List[Map[String, Any]], key: String): Int = {
    // simple count aggregation
    data.foldLeft(0) {
      case (acc, item) =>
        acc + (item.get(key).getOrElse(List.empty[Any]).size)
    }
  }
}

// TODO: add support for multiple aggregation keys
// TODO: consider using a more efficient data structure for aggregation
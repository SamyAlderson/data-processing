// DataProcessorTest.scala
// Copyright 2026
// Created by Samy Alderson

import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should.Matchers

class DataProcessorTest extends AnyFlatSpec with Matchers {

  import DataProcessor._

  "DataProcessor" should "clean invalid dates" in {
    val invalidDate = "2022-13-01"
    val cleanedDate = cleanDate(invalidDate)
    cleanedDate shouldBe "2022-01-01" // default to first of month if day is invalid
  }

  it should "transform data correctly" in {
    val input = List(1, 2, 3, 4, 5)
    val expected = List(1, 4, 9, 16, 25)
    val transformed = transform(input, _ * _)
    transformed shouldBe expected
  }

  it should "aggregate data correctly" in {
    val input = List(1, 2, 3, 4, 5)
    val expected = 15
    val aggregated = aggregate(input, _ + _)
    aggregated shouldBe expected
  }

  it should "handle empty data correctly" in {
    val emptyList = List.empty[Int]
    val expected = List.empty[Int]
    val transformed = transform(emptyList, _ * _)
    transformed shouldBe expected
  }

  it should "handle null data correctly" in {
    val input = List(1, null, 3, 4, 5)
    val expected = List(1, 0, 3, 4, 5) // replace null with 0
    val transformed = transform(input, _ * _)
    transformed shouldBe expected
  }

  // TODO: test data reader and validator classes
  // DEBUG: println("Running test")
}
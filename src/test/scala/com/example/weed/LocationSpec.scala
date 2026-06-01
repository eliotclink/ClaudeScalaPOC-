package com.example.weed

import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should.Matchers
import scala.collection.mutable

class LocationSpec extends AnyFlatSpec with Matchers {

  "Location ordering" should "sort by x first, then y" in {
    val locations = mutable.TreeSet(
      Location(5, 3),
      Location(2, 8),
      Location(2, 1),
      Location(5, 1)
    )
    locations.toList shouldBe List(
      Location(2, 1),
      Location(2, 8),
      Location(5, 1),
      Location(5, 3)
    )
  }

  it should "treat locations with the same x and y as equal" in {
    val locations = mutable.TreeSet(Location(3, 7), Location(3, 7))
    locations.size shouldBe 1
  }
}

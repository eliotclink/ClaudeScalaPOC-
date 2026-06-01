package com.example.weed

case class Location(x: Int, y: Int)

object Location {
  implicit val ordering: Ordering[Location] = Ordering.by(l => (l.x, l.y))
}

package com.example.weed

import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should.Matchers

import java.time.Instant

class WeederSpec extends AnyFlatSpec with Matchers {

  "Weeder" should "call the removeLocation callback with the weed's location on extermination" in {
    var removedLocation: Option[Location] = None
    val weeder = Weeder()
    weeder.onLocationRemoved(loc => removedLocation = Some(loc))

    val weed  = Weed("abc123", Location(5, 10))
    val event = WeedAppeared(weed, Instant.now())
    weeder.exterminate(event)

    removedLocation shouldBe Some(Location(5, 10))
  }

  it should "not fail if no removeLocation callback has been set" in {
    val weeder = Weeder()
    val weed   = Weed("abc123", Location(3, 7))
    val event  = WeedAppeared(weed, Instant.now())

    noException should be thrownBy weeder.exterminate(event)
  }
}

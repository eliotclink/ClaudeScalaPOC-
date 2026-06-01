package com.example.weed

import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should.Matchers

class WeedGeneratorSpec extends AnyFlatSpec with Matchers {

  "WeedGenerator" should "call the callback with a weed when started" in {
    var captured: Option[Weed] = None
    val generator = WeedGenerator(weed => captured = Some(weed))
    generator.start()
    Thread.sleep(500)
    generator.stop()

    captured shouldBe defined
  }

  it should "generate weeds with x and y coordinates between 1 and 20" in {
    var captured: Option[Weed] = None
    val generator = WeedGenerator(weed => captured = Some(weed))
    generator.start()
    Thread.sleep(500)
    generator.stop()

    val location = captured.get.location
    location.x should (be >= 1 and be <= 20)
    location.y should (be >= 1 and be <= 20)
  }

  it should "remove an existing location without error" in {
    var captured: Option[Weed] = None
    val generator = WeedGenerator(weed => captured = Some(weed))
    generator.start()
    Thread.sleep(500)
    generator.stop()

    noException should be thrownBy generator.removeLocation(captured.get.location)
  }
}

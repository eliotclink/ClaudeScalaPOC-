package com.example.weed

class Weeder {
  private var removeLocation: Location => Unit = _ => ()

  def onLocationRemoved(f: Location => Unit): Unit = removeLocation = f

  def exterminate(event: WeedAppeared): Unit = {
    println(s"Exterminating weed [${event.weed.id}] at (${event.weed.location.x}, ${event.weed.location.y})")
    removeLocation(event.weed.location)
  }
}

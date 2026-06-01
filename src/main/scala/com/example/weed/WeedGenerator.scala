package com.example.weed

import org.slf4j.LoggerFactory

import java.util.UUID
import java.util.concurrent.{Executors, ScheduledExecutorService, TimeUnit}
import scala.collection.mutable
import scala.util.Random

class WeedGenerator(onWeed: Weed => Unit) {
  private val log = LoggerFactory.getLogger(getClass)
  private val activeLocations = mutable.TreeSet[Location]()
  private val scheduler: ScheduledExecutorService = Executors.newSingleThreadScheduledExecutor()

  def start(): Unit = {
    scheduler.scheduleAtFixedRate(() => {
      val location = Location(Random.between(1, 21), Random.between(1, 21))
      activeLocations.synchronized { activeLocations.add(location) }
      val weed = Weed(UUID.randomUUID().toString.take(8), location)
      println(s"Weed [${weed.id}] sprouted at (${location.x}, ${location.y}). Active locations: ${activeLocations.synchronized(activeLocations.toList)}")
      onWeed(weed)
    }, 0, 3, TimeUnit.SECONDS)
  }

  def removeLocation(location: Location): Unit = {
    val removed = activeLocations.synchronized { activeLocations.remove(location) }
    if (!removed) log.error(s"Attempted to remove location (${location.x}, ${location.y}) but no weed was found there")
  }

  def stop(): Unit = scheduler.shutdown()
}

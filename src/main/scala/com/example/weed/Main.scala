package com.example.weed

import com.example.weed.event.{WeedPublisher, WeedSubscriber}
import org.apache.pekko.actor.typed.{ActorRef, ActorSystem}
import org.apache.pekko.actor.typed.scaladsl.Behaviors

import scala.concurrent.{Await, Promise}
import scala.concurrent.duration.*

@main def run(): Unit = {
  val weeder  = Weeder()
  val promise = Promise[ActorRef[Weed]]()

  val guardian = Behaviors.setup[Nothing] { ctx =>
    val publisher = ctx.spawn(WeedPublisher(), "weed-publisher")
    promise.success(publisher)
    ctx.spawn(WeedSubscriber(weeder), "weed-subscriber")
    Behaviors.empty
  }

  val system    = ActorSystem[Nothing](guardian, "weed-system")
  val publisher = Await.result(promise.future, 5.seconds)
  val generator = WeedGenerator(weed => publisher ! weed)

  weeder.onLocationRemoved(generator.removeLocation)
  generator.start()

  sys.addShutdownHook(system.terminate())
  Await.result(system.whenTerminated, Duration.Inf)
}

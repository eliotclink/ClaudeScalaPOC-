package com.example.weed.event

import com.example.weed.{Weed, WeedAppeared}
import org.apache.pekko.actor.typed.Behavior
import org.apache.pekko.actor.typed.eventstream.EventStream
import org.apache.pekko.actor.typed.scaladsl.Behaviors

import java.time.Instant

object WeedPublisher {
  def apply(): Behavior[Weed] = {
    Behaviors.setup { ctx =>
      ctx.log.info("WeedPublisher ready")
      Behaviors.receiveMessage { weed =>
        val event = WeedAppeared(weed, Instant.now())
        ctx.log.info(s"Publishing WeedAppeared for weed [${weed.id}] at (${weed.location.x}, ${weed.location.y})")
        ctx.system.eventStream ! EventStream.Publish(event)
        Behaviors.same
      }
    }
  }
}

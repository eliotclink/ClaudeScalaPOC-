package com.example.weed.event

import com.example.weed.{WeedAppeared, Weeder}
import org.apache.pekko.actor.typed.Behavior
import org.apache.pekko.actor.typed.eventstream.EventStream
import org.apache.pekko.actor.typed.scaladsl.Behaviors

object WeedSubscriber {
  def apply(weeder: Weeder): Behavior[WeedAppeared] = {
    Behaviors.setup { ctx =>
      ctx.system.eventStream ! EventStream.Subscribe(ctx.self)
      ctx.log.info("WeedSubscriber subscribed to weed events")
      Behaviors.receiveMessage { event =>
        weeder.exterminate(event)
        Behaviors.same
      }
    }
  }
}

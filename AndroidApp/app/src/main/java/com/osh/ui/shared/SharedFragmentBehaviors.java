package com.osh.ui.shared;

import android.widget.Button;

import com.osh.core.actor.ActorCmds;
import com.osh.core.actor.TimerActor;
import com.osh.core.service.IActorService;
import com.osh.core.service.IServiceContext;

public class SharedFragmentBehaviors {

    public static void prepareDryTowelButton(Button button, IActorService actorService) {
        button.setOnClickListener(view -> {
            TimerActor dryTowel = (TimerActor) actorService.getActor("allRelays0.bathroomHeater");
            if (dryTowel.getValue(0) == 0) {
                actorService.publishCmd(dryTowel, ActorCmds.ACTOR_CMD_START);
            } else {
                actorService.publishCmd(dryTowel, ActorCmds.ACTOR_CMD_STOP);
            }
        });
    }
}

package com.osh.ui.shared;

import androidx.databinding.ObservableField;

import com.osh.core.actor.TimerActor;
import com.osh.core.service.IActorService;

public class SharedModelBindings {

    public static void bindDryTowel(IActorService actorService, ObservableField<Integer> secLeft) {
        ((TimerActor) actorService.getActor("allRelays0.bathroomHeater")).addItemChangeListener(item -> {
            secLeft.set(item.getValue(0) / 1000);
        }, true, () -> {return true;});
    }
}

package com.osh.ui.mobile;

import androidx.databinding.ObservableField;
import androidx.lifecycle.ViewModel;

import com.osh.core.actor.ToggleActor;
import com.osh.core.service.IServiceContext;
import com.osh.ui.shared.SharedModelBindings;

public class MiscModel extends ViewModel {

    private final IServiceContext serviceContext;

    public final ObservableField<Integer> dryTowelSecLeft = new ObservableField<>(0);

    public MiscModel(IServiceContext serviceContext) {
        this.serviceContext = serviceContext;

        setupDryTowel();
    }

    private void setupDryTowel() {
        SharedModelBindings.bindDryTowel(serviceContext.getActorService(), dryTowelSecLeft);
    }
}

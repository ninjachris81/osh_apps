package com.osh.ui.mobile;

import androidx.databinding.ObservableField;
import androidx.lifecycle.ViewModel;

import com.osh.core.actor.ToggleActor;
import com.osh.core.actor.ValueActor;
import com.osh.core.service.IServiceContext;
import com.osh.ui.shared.SharedModelBindings;

public class ACModel extends ViewModel {

    private final IServiceContext serviceContext;

    public final ObservableField<Boolean> powerState = new ObservableField<>(false);
    public final ObservableField<Integer> operationMode = new ObservableField<>(-1);
    public final ObservableField<Double> presetTemperature = new ObservableField<>(-1.0);

    public final ObservableField<Boolean> powerStateEnabled = new ObservableField<>(false);
    public final ObservableField<Boolean> operationModeEnabled = new ObservableField<>(false);
    public final ObservableField<Boolean> presetTemperatureEnabled = new ObservableField<>(false);


    public ACModel(IServiceContext serviceContext) {
        this.serviceContext = serviceContext;

        setupAirConditioner();
    }

    private void setupAirConditioner() {
        ((ToggleActor) serviceContext.getActorService().getActor("airconditioner.powerState")).addItemChangeListener(item -> {
            Boolean v = item.getValue();
            if (v == null) return;
            powerState.set(v);
            powerStateEnabled.set(true);
        }, true, () -> {return this != null;});

        ((ValueActor<Integer>) serviceContext.getActorService().getActor("airconditioner.operationMode")).addItemChangeListener(item -> {
            Object v = item.getValue();
            if (!(v instanceof Integer)) return;
            operationMode.set((Integer) v);
            operationModeEnabled.set(true);
        }, true, () -> {return this != null;});

        ((ValueActor<Double>) serviceContext.getActorService().getActor("airconditioner.presetTemperature")).addItemChangeListener(item -> {
            Object v =  item.getValue();
            if (!(v instanceof Double)) return;
            presetTemperature.set((Double) v);
            presetTemperatureEnabled.set(true);
        }, true, () -> {return this != null;});


    }
}

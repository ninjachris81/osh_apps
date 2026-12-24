package com.osh.ui.home;

import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.NumberPicker;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.osh.activity.MainActivityMobile;
import com.osh.core.actor.ActorCmds;
import com.osh.core.actor.ToggleActor;
import com.osh.core.actor.ValueActor;
import com.osh.core.service.IServiceContext;
import com.osh.ui.mobile.ACModel;
import com.osh.ui.mobile.ACModelFactory;
import com.osh.databinding.FragmentMobileAcBinding;


public class MobileACFragment extends Fragment {

    private FragmentMobileAcBinding binding;

    private IServiceContext serviceContext;

    private ACModel model;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

        MainActivityMobile mainActivity = (MainActivityMobile) getActivity();

        DisplayMetrics displayMetrics = new DisplayMetrics();
        getActivity().getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);

        serviceContext = mainActivity.getServiceContext();

        binding = FragmentMobileAcBinding.inflate(inflater, container, false);

        binding.airConditionerState.setOnClickListener(view -> {
            ToggleActor airConditioner = (ToggleActor) serviceContext.getActorService().getActor("airconditioner.powerState");
            serviceContext.getActorService().publishCmd(airConditioner, ActorCmds.ACTOR_CMD_TOGGLE);
        });

        model = new ViewModelProvider(mainActivity, new ACModelFactory(serviceContext)).get(ACModel.class);

        binding.setHomeData(model);

        NumberPicker picker = binding.presetTemperature;
        picker.setMinValue(20);
        picker.setMaxValue(30);
        picker.setWrapSelectorWheel(false);

        picker.setOnValueChangedListener((numberPicker, oldValue, newValue) -> {
            ValueActor airConditioner = (ValueActor) serviceContext.getActorService().getActor("airconditioner.presetTemperature");
            serviceContext.getActorService().publishCmd(airConditioner, ActorCmds.ACTOR_CMD_SET_VALUE, newValue);
        });

        binding.operationMode.addOnButtonCheckedListener((group, checkedId, isChecked) -> {
            if (isChecked) {
                int index = group.indexOfChild(group.findViewById(checkedId));
                ValueActor airConditioner = (ValueActor) serviceContext.getActorService().getActor("airconditioner.operationMode");
                serviceContext.getActorService().publishCmd(airConditioner, ActorCmds.ACTOR_CMD_SET_VALUE, index);
            }
        });

        return binding.getRoot();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}

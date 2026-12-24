package com.osh.util;

import android.view.View;
import androidx.databinding.BindingAdapter;
import androidx.databinding.InverseBindingAdapter;
import androidx.databinding.InverseBindingListener;
import com.google.android.material.button.MaterialButtonToggleGroup;

public class BindingAdapters {

    // 1. ViewModel -> UI (Sets checked button by 0-based index)
    @BindingAdapter("checkedIndex")
    public static void setCheckedIndex(MaterialButtonToggleGroup group, int index) {
        if (index >= 0 && index < group.getChildCount()) {
            int targetId = group.getChildAt(index).getId();
            if (group.getCheckedButtonId() != targetId) {
                group.check(targetId);
            }
        } else if (index == -1) {
            group.clearChecked();
        }
    }

    // 2. UI -> ViewModel (Reads index of currently checked button)
    @InverseBindingAdapter(attribute = "checkedIndex")
    public static int getCheckedIndex(MaterialButtonToggleGroup group) {
        int checkedId = group.getCheckedButtonId();
        if (checkedId == View.NO_ID) {
            return -1;
        }
        View checkedView = group.findViewById(checkedId);
        return group.indexOfChild(checkedView);
    }

    // 3. Notifies Data Binding when the selection changes
    @BindingAdapter("checkedIndexAttrChanged")
    public static void setCheckedIndexListener(
            MaterialButtonToggleGroup group,
            final InverseBindingListener attrChange) {
        if (attrChange == null) {
            return;
        }
        group.addOnButtonCheckedListener((toggleGroup, checkedId, isChecked) -> {
            if (isChecked) {
                attrChange.onChange();
            }
        });
    }
}

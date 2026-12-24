package com.osh.core.actor;

import com.osh.core.value.ValueGroup;
import com.osh.core.value.ValueType;

public class ValueActor<VALUE_TYPE> extends ActorBase<ValueActor, VALUE_TYPE> {

    @Override
    protected VALUE_TYPE _updateValue(Object newValue) {
        if (newValue != null) {
            return (VALUE_TYPE) newValue;
        } else {
            return null;
        }
    }

    public ValueActor(ValueGroup valueGroup, String id, ValueType valueType) {
        super(valueGroup, id, valueType);
    }

    @Override
    public boolean cmdSupported(ActorCmds cmd) {
        return cmd == ActorCmds.ACTOR_CMD_SET_VALUE;
    }

    @Override
    protected void _triggerCmd(ActorCmds cmd) {

    }



}

package com.osh.core.actor;

import com.osh.core.value.ValueGroup;
import com.osh.core.value.ValueType;

public class TimerActor extends ActorBase<TimerActor, Integer> {

    boolean isRunning = false;

    public TimerActor(ValueGroup valueGroup, String id, ValueType valueType) {
        super(valueGroup, id, valueType);
    }

    @Override
    public boolean cmdSupported(ActorCmds cmd) {
        switch(cmd) {
            case ACTOR_CMD_START:
            case ACTOR_CMD_STOP:
                return true;
            default:
                return false;
        }
    }

    @Override
    protected void _triggerCmd(ActorCmds cmd) {
        switch(cmd) {
            case ACTOR_CMD_START:
                isRunning = true;
                break;
            case ACTOR_CMD_STOP:
                isRunning = false;
                break;
        }
    }

    @Override
    protected Integer _updateValue(Object newValue) {
        if (newValue instanceof Integer) {
            return (Integer) newValue;
        } else {
            return null;
        }
    }
}

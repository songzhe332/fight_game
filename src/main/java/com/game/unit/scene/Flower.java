package com.game.unit.scene;

import com.game.item.Item;
import com.game.unit.UnitImpl;

public abstract class Flower extends UnitImpl {
    private State state = State.SMALL;
    public enum State{
        SMALL,
        MIDDLE,
        BIG
    }

    public State getState() {
        return state;
    }

    public void setState(State state) {
        this.state = state;
    }

    public State nextState(State state){
        return switch (state){
            case SMALL -> State.MIDDLE;
            default -> State.BIG;
        };
    }

    public Item getFlowerItem(){
        return null;
    }
}

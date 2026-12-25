package com.game.unit.animal;

import com.game.unit.*;

public class Bear extends Controllable {
    public Bear() {
        super(120.0f, 10.0f, Units.BEAR.getName());
    }

    @Override
    public void attack(UnitImpl target) {
        Skills.bite(this,target);
    }
}

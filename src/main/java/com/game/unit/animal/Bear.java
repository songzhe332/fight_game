package com.game.unit.animal;

import com.game.unit.Controllable;
import com.game.unit.Skills;
import com.game.unit.UnitImpl;
import com.game.unit.Units;

public class Bear extends Controllable {
    public Bear() {
        super(120.0f, 10.0f, Units.BEAR.getName());
    }

    @Override
    public void attack(UnitImpl target) {
        Skills.bite(this,target);
    }
}

package com.game.unit.animal;

import com.game.unit.Controllable;
import com.game.unit.Healer;
import com.game.unit.UnitImpl;
import com.game.unit.Units;

public class Cow extends Controllable implements Healer {
    public Cow() {
        super(110.0f, 0.0f, Units.COW.getName());
    }

    @Override
    public void attack(UnitImpl target) {
        heal(target);
    }

    @Override
    public void heal(UnitImpl target) {
        target.setHp(target.getHp() + 5);
    }
}

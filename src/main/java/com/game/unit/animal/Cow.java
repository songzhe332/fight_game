package com.game.unit.animal;

import com.game.unit.Controllable;
import com.game.unit.Healer;
import com.game.unit.UnitImpl;
import com.game.unit.Units;

public class Cow extends Controllable implements Healer {
    private int healCount;
    public Cow() {
        super(110.0f, 0.0f, Units.COW.getName());
    }

    @Override
    public void attack(UnitImpl target) {
        heal(this,target);
    }

    @Override
    public void heal(UnitImpl healer,UnitImpl target) {
        if(healCount % 2 == 0) {
            target.setHp(target.getHp() + 5);
            healCount++;
        }
        else {
            System.out.println("治疗处于冷却中");
        }
    }
}

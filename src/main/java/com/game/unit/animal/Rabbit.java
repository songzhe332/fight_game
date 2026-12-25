package com.game.unit.animal;

import com.game.unit.Controllable;
import com.game.unit.Skills;
import com.game.unit.UnitImpl;
import com.game.unit.Units;

public class Rabbit extends Controllable {
    public Rabbit(){
        super(100.0f,5.0f, Units.RABBIT.getName());
    }
    @Override
    public void attack(UnitImpl target) {
        Skills.bite(this,target);
    }
}

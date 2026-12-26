package com.game.unit.animal;

import com.game.unit.Controllable;
import com.game.unit.Skills;
import com.game.unit.UnitImpl;
import com.game.unit.Units;

import java.util.HashMap;

public class Tiger extends Controllable {
    private final HashMap<UnitImpl,Integer> bleedingUnits = new HashMap<>();
    public Tiger() {
        super(150.0f, 15.0f, Units.TIGER.getName());
    }

    public HashMap<UnitImpl, Integer> getBleedingUnits() {
        return bleedingUnits;
    }

    @Override
    public void attack(UnitImpl target) {
        Skills.bleedBase(this,target);
        if(bleedingUnits.containsKey(target)) {
            if (bleedingUnits.get(target) > 0) {
                target.setBleeding(false);
                bleedingUnits.put(target, bleedingUnits.get(target) - 1);
            }
        }
        else {
            target.setBleeding(true);
            bleedingUnits.put(target, 3);
            System.out.println(getName() + "为" + target.getName() + "施加了流血");
        }
    }
}

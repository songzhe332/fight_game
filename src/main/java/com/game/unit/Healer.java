package com.game.unit;

public interface Healer {
    default void heal(UnitImpl healer,UnitImpl target){
        System.out.println(healer.getName() + "治疗了" + target.getName());
    }
}

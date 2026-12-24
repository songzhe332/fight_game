package com.game.unit;

public class Skills {
    public static void bite(UnitImpl attacker,UnitImpl target){
        target.setHp(attacker.getHp() * 2);
        System.out.println(attacker.getName() + "咬了" + target.getName());
    }
}

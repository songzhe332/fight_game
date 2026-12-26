package com.game.unit;

public class Skills {
    public static void bite(UnitImpl attacker,UnitImpl target){
        attack(target,attacker.getDamage() * 2);
        System.out.println(attacker.getName() + "咬了" + target.getName());
    }

    public static void swordAttack(UnitImpl attacker,UnitImpl target){
        attack(target,attacker.getDamage() * 2.5f);
        System.out.println(attacker.getName() + "砍了" + target.getName());
    }

    public static void attack(UnitImpl target, float damage){
        target.setHp(target.getHp() - damage);
    }

    public static void bleedBase(UnitImpl attacker,UnitImpl target){
        attack(target,attacker.getDamage() * 2.5f);
        System.out.println(attacker.getName() + "狠狠的撕咬了" + target.getName());
    }
}

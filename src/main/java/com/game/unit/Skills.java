package com.game.unit;

import com.game.unit.enemy.trio.Trio;

public class Skills {
    public static void bite(UnitImpl attacker,UnitImpl target){
        attack(attacker,target,attacker.getDamage() * 2);
        System.out.println(attacker.getName() + "咬了" + target.getName());
    }

    public static void swordAttack(UnitImpl attacker,UnitImpl target){
        attack(attacker,target,attacker.getDamage() * 2.5f);
        System.out.println(attacker.getName() + "砍了" + target.getName());
    }

    public static void attack(UnitImpl attacker,UnitImpl target, float damage){
        if(target instanceof Trio trio){
            trio.setAttacker(attacker);
        }
        if(attacker.getHp() <= 0){
            attacker.setDied(true);
            return;
        }
        target.setHp(target.getHp() - damage);
    }

    public static void bleedBase(UnitImpl attacker,UnitImpl target){
        attack(attacker,target,attacker.getDamage() * 2.5f);
        System.out.println(attacker.getName() + "狠狠的撕咬了" + target.getName());
    }
}

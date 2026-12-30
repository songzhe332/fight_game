package com.game.unit.enemy;

import com.game.unit.Enemy;
import com.game.unit.debug.Debugger;
import com.game.unit.enemy.ghost.Ghost;
import com.game.unit.enemy.trio.Trio;
import com.game.unit.enemy.trio.TrioPart;
import com.game.unit.enemy.zombie.Zombie;

public enum Enemies {
    GHOST(Ghost.class,"鬼魂",false),
    TRIO(Trio.class,"三位一体",false),
    TRIO_PART(TrioPart.class,null,true),
    ZOMBIE(Zombie.class,"僵尸",false);
    final Class<? extends Enemy> type;
    final String name;
    final boolean hasParameter;
    Enemies(Class<? extends Enemy> type, String name,boolean hasParameter){
        this.type = type;
        this.name = name;
        this.hasParameter = hasParameter;
    }

    public Class<? extends Enemy> getType() {
        return type;
    }

    public boolean isHasParameter() {
        return hasParameter;
    }

    public String getName() {
        return name;
    }
}

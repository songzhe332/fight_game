package com.game.unit.enemy;

import com.game.unit.Enemy;
import com.game.unit.enemy.ghost.Ghost;
import com.game.unit.enemy.trio.Trio;
import com.game.unit.enemy.trio.TrioPart;
import com.game.unit.enemy.zombie.Zombie;

public enum Enemies {
    GHOST(Ghost.class,"鬼魂"),
    TRIO(Trio.class,"三位一体"),
    TRIO_PART(TrioPart.class,null),
    ZOMBIE(Zombie.class,"僵尸");
    final Class<? extends Enemy> type;
    final String name;
    Enemies(Class<? extends Enemy> type, String name){
        this.type = type;
        this.name = name;
    }

    public Class<? extends Enemy> getType() {
        return type;
    }

    public String getName() {
        return name;
    }
}

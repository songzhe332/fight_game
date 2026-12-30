package com.game.unit.enemy;

import com.game.unit.Enemy;
import com.game.unit.enemy.gemini.Gemini;
import com.game.unit.enemy.ghost.Ghost;
import com.game.unit.enemy.trio.Trio;
import com.game.unit.enemy.trio.TrioPart;
import com.game.unit.enemy.zombie.Zombie;

public enum Enemies {
    GHOST(Ghost.class,"鬼魂",false,true,45),
    TRIO(Trio.class,"三位一体",false,true,45),
    TRIO_PART(TrioPart.class,null,true,false,0),
    ZOMBIE(Zombie.class,"僵尸",false,true,75),
    GEMINI(Gemini.class,"双子",false,true,45);
    final Class<? extends Enemy> type;
    final String name;
    final boolean hasParameter;
    final boolean canSummon;
    final int rate;
    Enemies(Class<? extends Enemy> type, String name,boolean hasParameter,boolean canSummon,int rate){
        this.type = type;
        this.name = name;
        this.hasParameter = hasParameter;
        this.canSummon = canSummon;
        this.rate = rate;
    }

    public Class<? extends Enemy> getType() {
        return type;
    }

    public int getRate() {
        return rate;
    }

    public boolean isCanSummon() {
        return canSummon;
    }

    public boolean isHasParameter() {
        return hasParameter;
    }

    public String getName() {
        return name;
    }
}

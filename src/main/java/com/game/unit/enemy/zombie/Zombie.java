package com.game.unit.enemy.zombie;

import com.game.unit.Enemy;
import com.game.unit.enemy.Enemies;

public class Zombie extends Enemy {
    public Zombie(){
        super(90,4.5f, Enemies.ZOMBIE.getName());
    }
}

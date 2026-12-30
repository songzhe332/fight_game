package com.game.unit.enemy.ghost;

import com.game.unit.Enemy;
import com.game.unit.enemy.Enemies;

public class Ghost extends Enemy {
    public Ghost() {
        super(100, 6.0f, Enemies.GHOST.getName());
    }
}

package com.game.unit.enemy.gemini;

import com.game.Game;
import com.game.unit.Enemy;
import com.game.unit.UnitImpl;
import com.game.unit.enemy.Enemies;

public class Gemini extends Enemy {
    private Gemini another;
    public Gemini() {
        super(150.0f, 15.0f, Enemies.GEMINI.getName());
    }

    public void summonAnother(){
        Gemini another = new Gemini();
        this.setName("双子a");
        another.setName("双子b");
        Game.getGame().getTurn().getEnemies().add(another);
    }

    @Override
    public void setDied(boolean died) {
        if(another.getHp() <= 0 && this.getHp() <= 0) {
            System.out.println("双子全部阵亡");
            super.setDied(died);
        }
    }

    @Override
    public void attack(UnitImpl target) {
        super.attack(target);
    }
}

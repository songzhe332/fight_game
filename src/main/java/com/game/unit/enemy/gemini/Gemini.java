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
        another = new Gemini();
        this.setName("双子a");
        another.setName("双子b");
        another.setAnother(this);
        Game.getGame().getTurn().getEnemies().add(another);
    }

    public void setAnother(Gemini another) {
        this.another = another;
    }

    public Gemini getAnother() {
        return another;
    }

    @Override
    public void attack(UnitImpl target) {
        super.attack(target);
    }
}

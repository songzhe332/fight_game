package com.game.unit.villager;

import com.game.unit.Controllable;
import com.game.unit.Skills;
import com.game.unit.UnitImpl;

public class Villager extends Controllable {
    private boolean alReadyRob;
    private int talkCount;
    public Villager(String name) {
        super(115.0f, 7.0f, name);
    }

    public void setAlReadyRob(boolean alReadyRob) {
        this.alReadyRob = alReadyRob;
    }

    public boolean isAlReadyRob() {
        return alReadyRob;
    }

    public int getTalkCount() {
        return talkCount;
    }

    public void setTalkCount(int talkCount) {
        this.talkCount = talkCount;
    }

    @Override
    public void attack(UnitImpl target) {
        Skills.swordAttack(this,target);
    }
}

package com.game.field;

import com.game.Game;
import com.game.unit.Controllable;

public class HealField extends Field{
    public HealField(String name) {
        super(name,5);
    }

    @Override
    public void giveEffect() {
        super.giveEffect();
        for(Controllable controllable : Game.getGame().getTurn().getControllablesInTeam()){
            controllable.setHp(controllable.getHp() + 5);
        }
    }
}

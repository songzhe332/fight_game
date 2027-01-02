package com.game.item;

import com.game.Game;
import com.game.unit.Controllable;

public class Shit extends Item{
    public Shit(float price, String name) {
        super(price, name,true);
    }

    @Override
    public boolean use() {
        if(super.use()){
            Controllable current = Game.getGame().getTurn().getCurrentControllable();
            current.setHp(current.getHp() - 5);
            return true;
        }
        return false;
    }
}

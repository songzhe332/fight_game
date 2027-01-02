package com.game.item;

import com.game.Game;
import com.game.unit.Controllable;

public class Apple extends Item{
    private static final float HEALTH_RESUME = 5;
    public Apple(float price,String name) {
        super(price,name,true);
    }

    @Override
    public boolean use() {
        if(super.use()) {
            Controllable current = Game.getGame().getTurn().getCurrentControllable();
            current.setHp(current.getHp() + HEALTH_RESUME);
            return true;
        }
        return false;
    }
}

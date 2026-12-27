package com.game.unit.fairy;

import com.game.Game;
import com.game.Turn;
import com.game.field.HealField;
import com.game.unit.Controllable;
import com.game.unit.Healer;
import com.game.unit.UnitImpl;
import com.game.unit.Units;

public class Fairy extends Controllable implements Healer {
    public Fairy() {
        super(140.0f, 0.0f, Units.FAIRY.getName());
    }

    @Override
    public void heal(UnitImpl healer,UnitImpl target) {
        makeHealField();
    }

    public void makeHealField(){
        Turn turn = Game.getGame().getTurn();
        HealField healField = new HealField("治疗领域");
        if(turn.getCurrentField() == null || turn.getCurrentField().getFieldTimer() <= 1) {
            turn.setCurrentField(healField);
            System.out.println(getName() + "展开了" + healField.getName());
            healField.setFiledMaker(this);
        }
        else if(turn.getCurrentField().equals(healField)){
            System.out.println(healField.getName() + "已被展开");
        }
    }
}

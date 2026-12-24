package com.game.unit;

public class Rabbit extends Controllable{
    public Rabbit(){
        super(100.0f,5.0f,Units.RABBIT.getName());
    }
    @Override
    public void attack(UnitImpl target) {
        Skills.bite(this,target);
    }
}

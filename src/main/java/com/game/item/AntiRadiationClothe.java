package com.game.item;

public class AntiRadiationClothe extends Item{
    public AntiRadiationClothe(float price, String name) {
        super(price, name,false);
    }

    @Override
    public boolean use() {
        return false;
    }
}

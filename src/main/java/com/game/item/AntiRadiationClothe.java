package com.game.item;

public class AntiRadiationClothe extends Item{
    public AntiRadiationClothe(float price, String name) {
        super(price, name);
        setCanUse(false);
    }

    @Override
    public boolean use() {
        return false;
    }
}

package com.game.item.flower;

import com.game.item.Item;

public abstract class FlowerItem extends Item {
    public FlowerItem(float price, String name) {
        super(price, name,false);
    }

    @Override
    public boolean use() {
        return false;
    }
}

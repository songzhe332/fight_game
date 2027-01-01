package com.game.unit.scene;

import com.game.item.Item;
import com.game.item.flower.RoseItem;

public class Rose extends Flower{
    @Override
    public Item getFlowerItem() {
        return new RoseItem(20,"玫瑰");
    }
}

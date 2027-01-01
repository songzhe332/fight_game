package com.game.unit.scene;

import com.game.item.Item;
import com.game.item.flower.SunFlowerItem;

public class SunFlower extends Flower{
    @Override
    public Item getFlowerItem() {
        return new SunFlowerItem(15.0f,"向日葵");
    }
}
